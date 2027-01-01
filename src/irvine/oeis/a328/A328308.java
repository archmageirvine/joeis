package irvine.oeis.a328;

import irvine.math.ArithmeticDerivativeOrbit;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A328308 a(n) = 1 if k-th arithmetic derivative of n is zero for some k, otherwise 0.
 * @author Gregory Morse
 */
public class A328308 extends LambdaSequence {

  /** Construct the sequence. */
  public A328308() {
    super(0, n -> new ArithmeticDerivativeOrbit(Z.valueOf(n)).reachesZero() ? Z.ONE : Z.ZERO);
  }
}
