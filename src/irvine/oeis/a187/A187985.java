package irvine.oeis.a187;

import irvine.oeis.SignedPowerMultisets;
import irvine.oeis.triangle.ArraySelector;

/**
 * A187985
 * @author Gregory Morse
 */
public class A187985 extends ArraySelector {

  /** Construct the sequence. */
  public A187985() {
    super(1, new SignedPowerMultisets(), 1, n -> new int[] {n, 6});
  }
}
