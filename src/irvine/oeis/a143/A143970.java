package irvine.oeis.a143;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.triangle.Eigentriangle;

/**
 * A143970 Eigentriangle by rows, n terms of (10 * A002535) followed by A002535(n).
 * @author Gregory Morse
 */
public class A143970 extends Eigentriangle {

  /** Construct the sequence. */
  public A143970() {
    super(0, new LambdaSequence(0, n -> Z.valueOf(n == 0 ? 1 : 10)), Input.COLUMN);
  }
}
