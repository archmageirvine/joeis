package irvine.oeis.a117;

import irvine.oeis.a000.A000012;
import irvine.oeis.transform.ShiftMoebiusTransform;

/**
 * A117169 Row sums of triangle A117165 of Shift-Moebius transform coefficients and so equals the Shift-Moebius transform of [1,1,1,...].
 * @author Gregory Morse
 */
public class A117169 extends ShiftMoebiusTransform {

  /** Construct the sequence. */
  public A117169() {
    super(new A000012(), false);
  }
}
