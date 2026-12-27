package irvine.oeis.a346;

import irvine.math.q.Q;
import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000213;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A346588 Decimal expansion of the sum of reciprocals of tribonacci numbers A000213.
 * @author Gregory Morse
 */
public class A346588 extends RapidRationalSum {

  private A346588(final DirectSequence tribonacci) {
    super(1, 0, 3, k -> new Q(1, tribonacci.a(k)));
  }

  /** Construct the sequence. */
  public A346588() {
    this(DirectSequence.create(0, new A000213()));
  }
}
