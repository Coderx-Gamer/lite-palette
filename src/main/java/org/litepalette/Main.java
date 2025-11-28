package org.litepalette;

import dev.dewy.nbt.Nbt;
import dev.dewy.nbt.tags.collection.CompoundTag;

import java.io.File;
import java.io.IOException;

public class Main {
    public static final Nbt NBT = new Nbt();

    public static void main(String[] args) throws IOException {
        if (args.length != 1) {
            System.out.println("Error: Invalid arguments. Usage: java -jar ... <litematic path>");
            System.exit(1);
        }

        CompoundTag schematic = NBT.fromFile(new File(args[0]));
        CompoundTag regions = schematic.getCompound("Regions");

        regions.forEach(tag -> {
            if (tag instanceof CompoundTag region) {
                String name = tag.getName();
                CompoundTag size = region.getCompound("Size");

                if (size.getInt("x").getValue() != 16 ||
                    size.getInt("y").getValue() != 16 ||
                    size.getInt("z").getValue() != 16)
                {
                    System.out.println("Warning! Region '" + name + "' is not 16x16x16");
                }

                int blockStates = region.getList("BlockStatePalette").size();
                System.out.print(name + " : ");
                System.out.print(blockStates);
                System.out.print(" BlockStates : ");
                System.out.print((int) Math.ceil(Math.log(blockStates) / Math.log(2)));
                System.out.println(" Bits");
            }
        });
    }
}
