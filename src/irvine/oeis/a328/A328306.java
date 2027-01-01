package irvine.oeis.a328;

import irvine.math.ArithmeticDerivativeOrbit;
import irvine.math.z.Z;
import irvine.oeis.a276.A276086;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A328306 a(n) = 1 if k-th arithmetic derivative of A276086(n) is zero for some k, otherwise 0.
 * @author Gregory Morse
 */
public class A328306 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A328306() {
    super(0, new A276086(), n -> new ArithmeticDerivativeOrbit(n).reachesZero() ? Z.ONE : Z.ZERO);
  }
}
