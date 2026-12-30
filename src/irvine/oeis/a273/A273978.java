package irvine.oeis.a273;

import irvine.oeis.a278.A278985;

/**
 * A273978 List of words of length n over an alphabet of size 9 that are in standard order and which have the property that every letter that appears in the word is repeated.
 * @author Gregory Morse
 */
public class A273978 extends A278985 {

  /** Construct the sequence. */
  public A273978() {
    super(9);
  }

  @Override
  protected boolean accept(final int[] word) {
    final int[] counts = new int[10];
    for (final int d : word) {
      ++counts[d];
    }
    for (final int c : counts) {
      if (c == 1) {
        return false;
      }
    }
    return true;
  }
}
