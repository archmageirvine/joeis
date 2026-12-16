package irvine.oeis.a188;

import irvine.oeis.SymmetricZeroSumArray;
import irvine.oeis.SymmetricZeroSumArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A188179 Number of strictly increasing arrangements of n numbers in -(n+5)..(n+5) with sum zero.
 * @author Gregory Morse
 */
public class A188179 extends ArraySelector {

  /** Construct the sequence. */
  public A188179() {
    super(1, new SymmetricZeroSumArray(Rule.DISTINCT), 1, n -> new int[] {n, 7});
  }
}
