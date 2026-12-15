package irvine.oeis.a188;

import irvine.oeis.SymmetricZeroSumArray;
import irvine.oeis.SymmetricZeroSumArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A188006
 * @author Gregory Morse
 */
public class A188006 extends ArraySelector {

  /** Construct the sequence. */
  public A188006() {
    super(1, new SymmetricZeroSumArray(Rule.SIGNED_SQUARES), 1, n -> new int[] {6, n});
  }
}
