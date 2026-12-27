package irvine.oeis.a117;

import irvine.math.z.Z;
import irvine.oeis.PrependSequence;
import irvine.oeis.a000.A000004;
import irvine.oeis.transform.ShiftMoebiusTransform;

/**
 * A117168 Column 3 of triangle A117165 of Shift-Moebius coefficients and so equals the Shift-Moebius transform of [0,0,1,0,...].
 * @author Gregory Morse
 */
public class A117168 extends ShiftMoebiusTransform {

  /** Construct the sequence. */
  public A117168() {
    super(new PrependSequence(new A000004(), Z.ZERO, Z.ZERO, Z.ONE), false);
  }
}
