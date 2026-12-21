package irvine.oeis.a143;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.triangle.Eigentriangle;

/**
 * A143908 Eigentriangle by rows, n terms of (3 * A026150) followed by A026150(n).
 * @author Gregory Morse
 */
public class A143908 extends Eigentriangle {

  /** Construct the sequence. */
  public A143908() {
    super(0, new LambdaSequence(0, n -> Z.valueOf(n == 0 ? 1 : 3)), Input.COLUMN);
  }
}
