package irvine.oeis.a343;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.a005.A005165;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A343187 Decimal expansion of Sum_{k&gt;=1} 1/af(k), where af is the alternating factorial.
 * @author Gregory Morse
 */
public class A343187 extends RapidRationalSum {

  private A343187(final DirectSequence seq) {
    super(1, 1, 3, k -> new Q(Z.ONE, seq.a(k)));
  }

  /** Construct the sequence. */
  public A343187() {
    this(DirectSequence.create(0, new A005165()));
  }
}
