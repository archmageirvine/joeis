package irvine.oeis.a117;

import irvine.math.z.Z;
import irvine.oeis.PrependSequence;
import irvine.oeis.a000.A000004;
import irvine.oeis.transform.ShiftMoebiusTransform;

/**
 * A117172 Column 2 of triangle A117170 of Inverse-Shift-Moebius coefficients and so equals the Inverse-Shift-Moebius transform of [0,1,0,0,...].
 * @author Gregory Morse
 */
public class A117172 extends ShiftMoebiusTransform {

  /** Construct the sequence. */
  public A117172() {
    super(new PrependSequence(new A000004(), Z.ZERO, Z.ONE), true);
  }
}
