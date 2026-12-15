package irvine.oeis.a187;

import irvine.oeis.SignedPowerMultisets;
import irvine.oeis.triangle.ArraySelector;

/**
 * A187979
 * @author Gregory Morse
 */
public class A187979 extends ArraySelector {

  /** Construct the sequence. */
  public A187979() {
    super(1, new SignedPowerMultisets(), 1, n -> new int[] {n, n});
  }
}
