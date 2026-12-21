package irvine.oeis.a248;

import irvine.oeis.DirectSequence;
import irvine.oeis.LeastLambdaSequence;
import irvine.oeis.a000.A000984;

/**
 * A248125 Least positive integer m such that m + n divides C(2m,m) + C(2n,n), where C(2k,k) = (2k)!/(k!)^2.
 * @author Gregory Morse
 */
public class A248125 extends LeastLambdaSequence {

  private A248125(final DirectSequence central) {
    super(1, (n, m) -> central.a(m).add(central.a(n)).mod((long) m + n) == 0, 1, ONE);
  }

  /** Construct the sequence. */
  public A248125() {
    this(DirectSequence.forceCreate(0, new A000984()));
  }
}
