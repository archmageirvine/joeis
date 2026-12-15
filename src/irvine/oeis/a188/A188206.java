package irvine.oeis.a188;

import irvine.oeis.SymmetricZeroSumArray;
import irvine.oeis.SymmetricZeroSumArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A188206
 * @author Gregory Morse
 */
public class A188206 extends ArraySelector {

  /** Construct the sequence. */
  public A188206() {
    super(1, new SymmetricZeroSumArray(Rule.ORDINARY), 1, n -> new int[] {n, 4});
  }
}
