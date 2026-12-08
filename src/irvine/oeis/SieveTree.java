package irvine.oeis;

import java.util.function.BiFunction;

import irvine.math.z.Z;

/**
 * Binary-heap indexing for sieve trees whose two child maps are doubling and a row shift.
 * @author Gregory Morse
 */
public final class SieveTree {

  private final BiFunction<Z, Integer, Z> mShift;

  /**
   * Construct the tree with labels 1 and 2 at indices 0 and 1.
   * @param shift shift preserving the column, by one row down or up
   */
  public SieveTree(final BiFunction<Z, Integer, Z> shift) {
    mShift = shift;
  }

  /**
   * Return the parent of a sieve-tree label.
   * @param label positive label
   * @return the parent, with 1 fixed
   */
  public Z parent(final Z label) {
    return label.isEven() ? label.divide2() : mShift.apply(label, -1);
  }

  /**
   * Read a label along the bits of the heap index.
   * @param index zero-based heap index
   * @param mirrored whether doubling is the left child
   * @return the label
   */
  public Z label(final Z index, final boolean mirrored) {
    if (index.isZero()) {
      return Z.ONE;
    }
    Z label = Z.TWO;
    for (int bit = index.bitLength() - 2; bit >= 0; --bit) {
      label = index.testBit(bit) != mirrored ? label.multiply2() : mShift.apply(label, 1);
    }
    return label;
  }

  /**
   * Recover the heap index by undoing the two child maps.
   * @param label positive label
   * @param mirrored whether doubling is the left child
   * @return the heap index
   */
  public Z index(Z label, final boolean mirrored) {
    Z index = Z.ZERO;
    int bit = 0;
    while (label.compareTo(Z.TWO) > 0) {
      if (label.isEven() != mirrored) {
        index = index.setBit(bit);
      }
      label = parent(label);
      ++bit;
    }
    return label.equals(Z.TWO) ? index.setBit(bit) : index;
  }
}
