package irvine.oeis.a188;

import irvine.oeis.SymmetricZeroSumArray;
import irvine.oeis.SymmetricZeroSumArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A188003
 * @author Gregory Morse
 */
public class A188003 extends ArraySelector {

  /** Construct the sequence. */
  public A188003() {
    super(1, new SymmetricZeroSumArray(Rule.SIGNED_SQUARES), 1, n -> new int[] {3, n});
  }
}
