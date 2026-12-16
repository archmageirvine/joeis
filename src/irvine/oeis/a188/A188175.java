package irvine.oeis.a188;

import irvine.oeis.SymmetricZeroSumArray;
import irvine.oeis.SymmetricZeroSumArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A188175 Number of strictly increasing arrangements of n numbers in -(n+1)..(n+1) with sum zero.
 * @author Gregory Morse
 */
public class A188175 extends ArraySelector {

  /** Construct the sequence. */
  public A188175() {
    super(1, new SymmetricZeroSumArray(Rule.DISTINCT), 1, n -> new int[] {n, 3});
  }
}
