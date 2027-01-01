package irvine.oeis.a175;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A175727 Numbers k such that both A000203(k)-k-1 and A000203(k)-2*k-1 are prime numbers.
 * @author Gregory Morse
 */
public class A175727 extends FilterSequence {

  /** Construct the sequence. */
  public A175727() {
    super(1, new A000027(), n -> {
      final Z s = Functions.SIGMA1.z(n).subtract(n).subtract(1);
      return Predicates.PRIME.is(s.subtract(n)) && Predicates.PRIME.is(s);
    });
  }
}
