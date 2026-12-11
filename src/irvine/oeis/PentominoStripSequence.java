package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.lattice.Animal;

/**
 * Counts tilings of a strip by a specified set of pentominoes and small tiles.
 * @author Gregory Morse
 */
public class PentominoStripSequence extends StripTilingSequence {

  private static final String NAMES = "FILNPTUVWXYZ";
  private static final Animal[] PENTOMINOES = {
    animal(1, 0, 2, 0, 0, 1, 1, 1, 1, 2), // F
    animal(0, 0, 1, 0, 2, 0, 3, 0, 4, 0), // I
    animal(0, 0, 0, 1, 0, 2, 0, 3, 1, 3), // L
    animal(0, 0, 1, 0, 1, 1, 2, 1, 3, 1), // N
    animal(0, 0, 1, 0, 0, 1, 1, 1, 0, 2), // P
    animal(0, 0, 1, 0, 2, 0, 1, 1, 1, 2), // T
    animal(0, 0, 2, 0, 0, 1, 1, 1, 2, 1), // U
    animal(0, 0, 0, 1, 0, 2, 1, 2, 2, 2), // V
    animal(0, 0, 0, 1, 1, 1, 1, 2, 2, 2), // W
    animal(1, 0, 0, 1, 1, 1, 2, 1, 1, 2), // X
    animal(0, 0, 0, 1, 0, 2, 0, 3, 1, 1), // Y
    animal(0, 0, 1, 0, 1, 1, 1, 2, 2, 2), // Z
  };
  private static final Animal MONOMINO = animal(0, 0);
  private static final Animal DOMINO = animal(0, 0, 1, 0);

  static Animal pentomino(final char name) {
    final int k = NAMES.indexOf(name);
    if (k < 0) {
      throw new IllegalArgumentException("Unknown pentomino: " + name);
    }
    return PENTOMINOES[k];
  }

  private static Animal[] tiles(final String names, final int small) {
    final String selected = names.startsWith("-") ? NAMES.replace(names.substring(1), "") : names;
    final List<Animal> tiles = new ArrayList<>();
    for (int k = 0; k < selected.length(); ++k) {
      tiles.add(pentomino(selected.charAt(k)));
    }
    if (small == 1) {
      tiles.add(MONOMINO);
    } else if (small == 2) {
      tiles.add(DOMINO);
    } else if (small != 0) {
      throw new IllegalArgumentException("Invalid choice of small tile");
    }
    return tiles.toArray(new Animal[0]);
  }

  /**
   * Generate tilings by the indicated shapes.
   * @param width strip width
   * @param names pentomino names (or minus followed by one shape to exclude)
   * @param small zero for pentominoes only, one for monominoes, two for dominoes
   */
  public PentominoStripSequence(final int width, final String names, final int small) {
    this(width, names, small, '\0');
  }

  /**
   * Generate tilings with a given shape appearing exactly once.
   * @param width strip width
   * @param names names of unrestricted pentominoes
   * @param small zero for pentominoes only, one for monominoes, two for dominoes
   * @param marked pentomino to use exactly once or the null character
   */
  public PentominoStripSequence(final int width, final String names, final int small, final char marked) {
    super(width, tiles(names, small), marked == '\0' ? null : pentomino(marked));
  }
}
