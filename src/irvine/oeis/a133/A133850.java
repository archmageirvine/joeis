package irvine.oeis.a133;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.ConvolutionSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.LimitedPartCountPartitions;

/**
 * A133850 Number of partitions of n into two primes and a semiprime.
 * @author Gregory Morse
 */
public class A133850 extends ConvolutionSequence {

  /** Construct the sequence. */
  public A133850() {
    super(1, new LimitedPartCountPartitions(1, 2, 2, Predicates.PRIME::is, false),
      new LambdaSequence(0, n -> n >= 1 && Predicates.SEMIPRIME.is(n) ? Z.ONE : Z.ZERO));
  }
}
