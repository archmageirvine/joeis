package irvine.oeis.a096;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.cons.SquareRootPeriod;

/**
 * A096496 Number of distinct primes in the periodic part of the continued fraction for sqrt(prime(n)).
 * @author Gregory Morse
 */
public class A096496 extends LambdaSequence {

  /** Construct the sequence. */
  public A096496() {
    super(1, n -> Z.valueOf(SquareRootPeriod.terms(Functions.PRIME.l(n)).distinct().filter(Predicates.PRIME::is).count()));
  }
}
