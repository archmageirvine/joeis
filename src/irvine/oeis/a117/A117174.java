package irvine.oeis.a117;

import irvine.oeis.a000.A000012;
import irvine.oeis.transform.ShiftMoebiusTransform;

/**
 * A117174 Row sums of triangle A117170 of Inverse-Shift-Moebius coefficients and so equals the Inverse-Shift-Moebius transform of [1,1,1,...].
 * @author Gregory Morse
 */
public class A117174 extends ShiftMoebiusTransform {

  /** Construct the sequence. */
  public A117174() {
    super(new A000012(), true);
  }
}
