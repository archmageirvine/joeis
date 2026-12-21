package irvine.oeis.a301;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.oeis.LambdaSequence;

/**
 * A301274 Denominator of mean of first n primes.
 * @author Gregory Morse
 */
public class A301274 extends LambdaSequence {

  /** Construct the sequence. */
  public A301274() {
    super(1, n -> new Q(Integers.SINGLETON.sum(1, n, i -> Functions.PRIME.z(i)), n).den());
  }
}
