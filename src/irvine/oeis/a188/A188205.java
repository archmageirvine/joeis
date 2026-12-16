package irvine.oeis.a188;

import irvine.oeis.SymmetricZeroSumArray;
import irvine.oeis.SymmetricZeroSumArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A188205 Number of nondecreasing arrangements of n numbers in -(n+1)..(n+1) with sum zero.
 * @author Gregory Morse
 */
public class A188205 extends ArraySelector {

  /** Construct the sequence. */
  public A188205() {
    super(1, new SymmetricZeroSumArray(Rule.ORDINARY), 1, n -> new int[] {n, 3});
  }
}
