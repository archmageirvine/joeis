package irvine.oeis.a188;

import irvine.oeis.SymmetricZeroSumArray;
import irvine.oeis.SymmetricZeroSumArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A188232 Number of nondecreasing arrangements of n numbers in -(n+3)..(n+3) with sum zero and not more than two numbers equal.
 * @author Gregory Morse
 */
public class A188232 extends ArraySelector {

  /** Construct the sequence. */
  public A188232() {
    super(1, new SymmetricZeroSumArray(Rule.TWICE), 1, n -> new int[] {n, 5});
  }
}
