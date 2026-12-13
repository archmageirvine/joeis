package irvine.oeis.a134;

import java.util.HashSet;
import java.util.Set;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A134194 a(n) = the smallest positive divisor of n that does not occur among the exponents in the prime factorization of n.
 * @author Gregory Morse
 */
public class A134194 extends LambdaSequence {

  private static Z least(final long n) {
    final FactorSequence fs = Jaguar.factor(n);
    final Set<Z> exponents = new HashSet<>();
    for (final Z p : fs.toZArray()) {
      exponents.add(Z.valueOf(fs.getExponent(p)));
    }
    for (final Z d : fs.divisorsSorted()) {
      if (!exponents.contains(d)) {
        return d;
      }
    }
    throw new IllegalStateException();
  }

  /** Construct the sequence. */
  public A134194() {
    super(1, A134194::least);
  }
}
