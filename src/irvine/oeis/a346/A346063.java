package irvine.oeis.a346;

import irvine.math.function.Functions;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a039.A039634;

/**
 * A346063 a(n) = primepi(A039634(prime(n)^2-1)).
 * @author Gregory Morse
 */
public class A346063 extends LambdaSequence {

  /** Construct the sequence. */
  public A346063() {
    this(DirectSequence.forceCreate(1, new A039634()));
  }

  private A346063(final DirectSequence a039634) {
    super(1, n -> Functions.PRIME_PI.z(a039634.a(Functions.PRIME.z(n).square().subtract(1))));
  }
}
