package irvine.oeis.a117;

import irvine.math.z.Z;
import irvine.oeis.PrependSequence;
import irvine.oeis.a000.A000004;
import irvine.oeis.transform.ShiftMoebiusTransform;

/**
 * A117167 Column 2 of triangle A117165 of Shift-Moebius coefficients and so equals the Shift-Moebius transform of [0,1,0,0,...].
 * @author Gregory Morse
 */
public class A117167 extends ShiftMoebiusTransform {

  /** Construct the sequence. */
  public A117167() {
    super(new PrependSequence(new A000004(), Z.ZERO, Z.ONE), false);
  }
}
