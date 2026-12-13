package irvine.oeis;

import irvine.math.z.Z;

/**
 * Heights of binary and ordered trees in Dyck encoding.
 * @author Gregory Morse
 */
public final class CatalanTreeHeight {

  private CatalanTreeHeight() { }

  /**
   * Return the height of the binary tree.
   */
  public static Z binary(final Z tree) {
    final int[] pending = new int[tree.bitLength() / 2];
    int size = 0;
    int depth = 0;
    int height = 0;
    for (int j = tree.bitLength() - 1; j >= 0; --j) {
      if (tree.testBit(j)) {
        pending[size++] = ++depth;
        height = Math.max(height, depth);
      } else {
        depth = pending[--size];
      }
    }
    return Z.valueOf(height);
  }

  /**
   * Return the height of the ordered tree.
   */
  public static Z ordered(final Z tree) {
    int height = 0;
    int depth = 0;
    for (int j = tree.bitLength() - 1; j >= 0; --j) {
      depth += tree.testBit(j) ? 1 : -1;
      height = Math.max(height, depth);
    }
    return Z.valueOf(height);
  }
}
