package irvine.oeis.a188;

import irvine.oeis.SymmetricZeroSumArray;
import irvine.oeis.SymmetricZeroSumArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A188235
 * @author Gregory Morse
 */
public class A188235 extends ArraySelector {

  /** Construct the sequence. */
  public A188235() {
    super(1, new SymmetricZeroSumArray(Rule.TWICE), 1, n -> new int[] {n, 8});
  }
}
