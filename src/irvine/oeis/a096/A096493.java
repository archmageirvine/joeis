package irvine.oeis.a096;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.cons.SquareRootPeriod;

/**
 * A096493 Number of distinct primes in continued fraction period of square root of n.
 * @author Gregory Morse
 */
public class A096493 extends LambdaSequence {

  /** Construct the sequence. */
  public A096493() {
    super(1, n -> Z.valueOf(SquareRootPeriod.terms(n).distinct().filter(Predicates.PRIME::is).count()));
  }
}
