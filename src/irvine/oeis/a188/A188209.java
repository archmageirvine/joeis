package irvine.oeis.a188;

import irvine.oeis.SymmetricZeroSumArray;
import irvine.oeis.SymmetricZeroSumArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A188209 Number of nondecreasing arrangements of n numbers in -(n+5)..(n+5) with sum zero.
 * @author Gregory Morse
 */
public class A188209 extends ArraySelector {

  /** Construct the sequence. */
  public A188209() {
    super(1, new SymmetricZeroSumArray(Rule.ORDINARY), 1, n -> new int[] {n, 7});
  }
}
