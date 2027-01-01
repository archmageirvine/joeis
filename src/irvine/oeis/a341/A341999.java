package irvine.oeis.a341;

import irvine.math.ArithmeticDerivativeOrbit;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A341999 a(n) = 1 if the k-th arithmetic derivative is nonzero for all k &gt;= 0, otherwise 0.
 * @author Gregory Morse
 */
public class A341999 extends LambdaSequence {

  /** Construct the sequence. */
  public A341999() {
    super(0, n -> new ArithmeticDerivativeOrbit(Z.valueOf(n)).reachesZero() ? Z.ZERO : Z.ONE);
  }
}
