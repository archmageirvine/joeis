package irvine.oeis.a162;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A162213 a(n) = the smallest positive multiple of n with exactly n digits when written in binary.
 * @author Gregory Morse
 */
public class A162213 extends LambdaSequence {

  /** Construct the sequence. */
  public A162213() {
    super(1, n -> new Q(Z.TWO.pow(Z.valueOf(n).subtract(1)), n).ceiling().multiply(n));
  }
}
