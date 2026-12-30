package irvine.oeis.a157;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A157188 Number of ways to write prime(n) as p*q-(p+q) with primes p&lt;=q.
 * @author Gregory Morse
 */
public class A157188 extends LambdaSequence {

  /** Construct the sequence. */
  public A157188() {
    super(1, n -> A157187.representations(Functions.PRIME.z(n).add(1)));
  }
}
