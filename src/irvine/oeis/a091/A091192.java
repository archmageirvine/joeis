package irvine.oeis.a091;

import irvine.factor.factor.Jaguar;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005101;

/**
 * A091192 Abundant numbers having at least one abundant proper divisor.
 * @author Gregory Morse
 */
public class A091192 extends FilterSequence {

  /** Construct the sequence. */
  public A091192() {
    super(1, new A005101(), n -> java.util.Arrays.stream(Jaguar.factor(n).divisors()).anyMatch(d -> !d.equals(n) && Predicates.ABUNDANT.is(d)));
  }
}
