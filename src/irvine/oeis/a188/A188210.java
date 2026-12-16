package irvine.oeis.a188;

import irvine.oeis.SymmetricZeroSumArray;
import irvine.oeis.SymmetricZeroSumArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A188210 Number of nondecreasing arrangements of n numbers in -(n+6)..(n+6) with sum zero.
 * @author Gregory Morse
 */
public class A188210 extends ArraySelector {

  /** Construct the sequence. */
  public A188210() {
    super(1, new SymmetricZeroSumArray(Rule.ORDINARY), 1, n -> new int[] {n, 8});
  }
}
