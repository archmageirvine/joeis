package irvine.oeis.a340;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000111;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A340315 Decimal expansion of sum of reciprocals of A000111(n) (where A000111(n) is the n-th Euler or up/down number).
 * @author Gregory Morse
 */
public class A340315 extends RapidRationalSum {

  private A340315(final DirectSequence terms) {
    super(1, 0, 3, k -> new Q(Z.ONE, terms.a(k)));
  }

  /** Construct the sequence. */
  public A340315() {
    this(DirectSequence.create(0, new A000111()));
  }
}
