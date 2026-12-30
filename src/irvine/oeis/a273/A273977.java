package irvine.oeis.a273;

import irvine.oeis.a278.A278985;

/**
 * A273977 Words over an alphabet of size 9 that are in standard order with at least one letter repeated.
 * @author Gregory Morse
 */
public class A273977 extends A278985 {

  /** Construct the sequence. */
  public A273977() {
    super(9);
  }

  @Override
  protected boolean accept(final int[] word) {
    return word[word.length - 1] != word.length;
  }
}
