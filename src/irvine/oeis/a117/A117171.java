package irvine.oeis.a117;

import irvine.math.z.Z;
import irvine.oeis.PrependSequence;
import irvine.oeis.a000.A000004;
import irvine.oeis.transform.ShiftMoebiusTransform;

/**
 * A117171 Column 1 of triangle A117170 of Inverse-Shift-Moebius coefficients and so equals the Inverse-Shift-Moebius transform of [1,0,0,0,...].
 * @author Gregory Morse
 */
public class A117171 extends ShiftMoebiusTransform {

  /** Construct the sequence. */
  public A117171() {
    super(new PrependSequence(new A000004(), Z.ONE), true);
  }
}
