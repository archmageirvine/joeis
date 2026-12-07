package irvine.oeis.a358;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A358672 a(n) = 1 if for all factorizations of n as x*y, the sum (x * y') + (x' * y) is carryfree when the addition is done in the primorial base, otherwise 0. Here u' stands for A003415(u), the arithmetic derivative of u.
 * addition is done in the primorial base, otherwise 0. Here u' stands for A003415(u), the arithmetic derivative of
 * u.
 * @author Gregory Morse
 */
public class A358672 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A358672() {
    super(1, new A358235(), (n, v) -> v.equals(Functions.SIGMA0.z(n).add(1).divide2()) ? Z.ONE : Z.ZERO);
  }
}
