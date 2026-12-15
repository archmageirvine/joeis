package irvine.oeis.a187;

import irvine.oeis.SignedPowerMultisets;
import irvine.oeis.triangle.ArraySelector;

/**
 * A187987
 * @author Gregory Morse
 */
public class A187987 extends ArraySelector {

  /** Construct the sequence. */
  public A187987() {
    super(1, new SignedPowerMultisets(), 1, n -> new int[] {n, 8});
  }
}
