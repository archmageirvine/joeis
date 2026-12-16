package irvine.oeis.a188;

import irvine.oeis.SymmetricZeroSumArray;
import irvine.oeis.SymmetricZeroSumArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A188177 Number of strictly increasing arrangements of n numbers in -(n+3)..(n+3) with sum zero.
 * @author Gregory Morse
 */
public class A188177 extends ArraySelector {

  /** Construct the sequence. */
  public A188177() {
    super(1, new SymmetricZeroSumArray(Rule.DISTINCT), 1, n -> new int[] {n, 5});
  }
}
