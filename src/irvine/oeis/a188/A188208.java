package irvine.oeis.a188;

import irvine.oeis.SymmetricZeroSumArray;
import irvine.oeis.SymmetricZeroSumArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A188208 Number of nondecreasing arrangements of n numbers in -(n+4)..(n+4) with sum zero.
 * @author Gregory Morse
 */
public class A188208 extends ArraySelector {

  /** Construct the sequence. */
  public A188208() {
    super(1, new SymmetricZeroSumArray(Rule.ORDINARY), 1, n -> new int[] {n, 6});
  }
}
