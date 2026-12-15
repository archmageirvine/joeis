package irvine.oeis.a187;

import irvine.oeis.SignedPowerMultisets;
import irvine.oeis.triangle.ArraySelector;

/**
 * A187981
 * @author Gregory Morse
 */
public class A187981 extends ArraySelector {

  /** Construct the sequence. */
  public A187981() {
    super(1, new SignedPowerMultisets(), 1, n -> new int[] {n, 2});
  }
}
