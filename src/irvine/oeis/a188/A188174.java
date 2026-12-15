package irvine.oeis.a188;

import irvine.oeis.SymmetricZeroSumArray;
import irvine.oeis.SymmetricZeroSumArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A188174
 * @author Gregory Morse
 */
public class A188174 extends ArraySelector {

  /** Construct the sequence. */
  public A188174() {
    super(1, new SymmetricZeroSumArray(Rule.DISTINCT), 1, n -> new int[] {n, n});
  }
}
