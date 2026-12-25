package irvine.oeis.a317;

import irvine.oeis.LambdaSequence;
import irvine.oeis.recur.PrimeNestCounts;

/**
 * A317241 Number of representations of n of the form 1 + p1 * (1 + p2* ... * (1 + p_j)...), where [p1, ..., p_j] is a (possibly empty) list of distinct primes.
 * @author Gregory Morse
 */
public class A317241 extends LambdaSequence {

  /** Construct the sequence. */
  public A317241() {
    super(1, new PrimeNestCounts()::count);
  }
}
