package irvine.oeis.a107;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A107258 Numbers not representable as Fibonacci(i) + triangular(j), i,j&gt;=0.
 * @author Gregory Morse
 */
public class A107258 extends FilterSequence {

  /** Construct the sequence. */
  public A107258() {
    super(1, new A000027(), n -> {
      for (int k = 0; ; ++k) {
        final Z d = n.subtract(Functions.FIBONACCI.z(k));
        if (d.signum() < 0) {
          return true;
        }
        if (Predicates.TRIANGULAR.is(d)) {
          return false;
        }
      }
    });
  }
}
