package irvine.oeis.a198;

import irvine.factor.factor.Jaguar;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005101;

/**
 * A198471 Abundant numbers that are smaller than the sum of their deficient divisors.
 * @author Gregory Morse
 */
public class A198471 extends FilterSequence {

  /** Construct the sequence. */
  public A198471() {
    super(1, new A005101(), n -> java.util.Arrays.stream(Jaguar.factor(n).divisors()).filter(Predicates.DEFICIENT::is).reduce(Z.ZERO, Z::add).compareTo(n) > 0);
  }
}
