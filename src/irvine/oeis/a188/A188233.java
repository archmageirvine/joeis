package irvine.oeis.a188;

import irvine.oeis.SymmetricZeroSumArray;
import irvine.oeis.SymmetricZeroSumArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A188233 Number of nondecreasing arrangements of n numbers in -(n+4)..(n+4) with sum zero and not more than two numbers equal.
 * @author Gregory Morse
 */
public class A188233 extends ArraySelector {

  /** Construct the sequence. */
  public A188233() {
    super(1, new SymmetricZeroSumArray(Rule.TWICE), 1, n -> new int[] {n, 6});
  }
}
