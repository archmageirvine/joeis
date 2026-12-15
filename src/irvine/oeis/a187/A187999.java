package irvine.oeis.a187;

import irvine.oeis.SymmetricZeroSumArray;
import irvine.oeis.SymmetricZeroSumArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A187999
 * @author Gregory Morse
 */
public class A187999 extends ArraySelector {

  /** Construct the sequence. */
  public A187999() {
    super(1, new SymmetricZeroSumArray(Rule.SIGNED_SQUARES), 1, n -> new int[] {n, 6});
  }
}
