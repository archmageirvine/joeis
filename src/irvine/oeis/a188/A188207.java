package irvine.oeis.a188;

import irvine.oeis.SymmetricZeroSumArray;
import irvine.oeis.SymmetricZeroSumArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A188207 Number of nondecreasing arrangements of n numbers in -(n+3)..(n+3) with sum zero.
 * @author Gregory Morse
 */
public class A188207 extends ArraySelector {

  /** Construct the sequence. */
  public A188207() {
    super(1, new SymmetricZeroSumArray(Rule.ORDINARY), 1, n -> new int[] {n, 5});
  }
}
