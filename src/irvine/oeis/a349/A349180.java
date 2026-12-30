package irvine.oeis.a349;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A349180 Coreful harmonic numbers: nonsquarefree numbers k such that the harmonic mean of the coreful divisors of k is an integer.
 * @author Gregory Morse
 */
public class A349180 extends FilterSequence {

  /** Construct the sequence. */
  public A349180() {
    super(1, new A000027(), n -> {
      final Z t = n.divide(Functions.RAD.z(n));
      return !t.isOne() && n.multiply(Functions.SIGMA0.z(t)).mod(Functions.SIGMA1.z(t)).isZero();
    });
  }
}
