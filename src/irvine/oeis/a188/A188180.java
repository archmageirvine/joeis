package irvine.oeis.a188;

import irvine.oeis.SymmetricZeroSumArray;
import irvine.oeis.SymmetricZeroSumArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A188180 Number of strictly increasing arrangements of n numbers in -(n+6)..(n+6) with sum zero.
 * @author Gregory Morse
 */
public class A188180 extends ArraySelector {

  /** Construct the sequence. */
  public A188180() {
    super(1, new SymmetricZeroSumArray(Rule.DISTINCT), 1, n -> new int[] {n, 8});
  }
}
