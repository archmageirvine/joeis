package irvine.oeis.a106;

import irvine.math.function.Functions;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a024.A024451;

/**
 * A106830 Numerator of Sum_{ primes p &lt;= n} 1/p.
 * @author Gregory Morse
 */
public class A106830 extends LambdaSequence {

  /** Construct the sequence. */
  public A106830() {
    this(DirectSequence.forceCreate(0, new A024451()));
  }

  private A106830(final DirectSequence a024451) {
    super(1, n -> a024451.a(Functions.PRIME_PI.z(n)));
  }
}
