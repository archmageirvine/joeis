package irvine.oeis.a188;

import irvine.oeis.SymmetricZeroSumArray;
import irvine.oeis.SymmetricZeroSumArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A188176
 * @author Gregory Morse
 */
public class A188176 extends ArraySelector {

  /** Construct the sequence. */
  public A188176() {
    super(1, new SymmetricZeroSumArray(Rule.DISTINCT), 1, n -> new int[] {n, 4});
  }
}
