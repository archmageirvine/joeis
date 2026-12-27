package irvine.oeis.a183;

import irvine.factor.factor.Jaguar;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A183104 a(n) = product of divisors of n that are perfect powers.
 * @author Gregory Morse
 */
public class A183104 extends LambdaSequence {

  protected A183104(final boolean include) {
    super(1, n -> {
      Z prod = Z.ONE;
      for (final Z d : Jaguar.factor(n).divisors()) {
        if (Predicates.POWER.is(d) == include) {
          prod = prod.multiply(d);
        }
      }
      return prod;
    });
  }

  /** Construct the sequence. */
  public A183104() {
    this(true);
  }
}
