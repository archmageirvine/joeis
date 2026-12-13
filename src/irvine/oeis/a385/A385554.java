package irvine.oeis.a385;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a349.A349593;

/**
 * A385554 Period of {binomial(N,n) mod 10: N in Z}.
 * @author Gregory Morse
 */
public class A385554 extends LambdaSequence {

  /** Construct the sequence. */
  public A385554() {
    super(0, n -> A349593.period(n, 10));
  }
}
