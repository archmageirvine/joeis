package irvine.oeis.a143;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.triangle.Eigentriangle;

/**
 * A143966 Eigentriangle with row sums = A001333 starting (1, 3, 7, 17, 41, 99, ...).
 * @author Gregory Morse
 */
public class A143966 extends Eigentriangle {

  /** Construct the sequence. */
  public A143966() {
    super(0, new LambdaSequence(0, n -> Z.valueOf(n == 0 ? 1 : 2)), Input.COLUMN);
  }
}
