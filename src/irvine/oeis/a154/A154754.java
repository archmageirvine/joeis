package irvine.oeis.a154;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a386.A386236;

/**
 * A154754 Ratio of the period and the reduced period of the Fibonacci 3-step sequence A000073 mod prime(n).
 * @author Gregory Morse
 */
public class A154754 extends FilterSequence {

  /** Construct the sequence. */
  public A154754() {
    super(1, new A386236(), (k, v) -> Predicates.PRIME.is(k));
  }
}
