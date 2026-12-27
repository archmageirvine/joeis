package irvine.oeis.a346;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.a089.A089723;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A346402 Decimal expansion of Sum_{k&gt;=1} A089723(k)/2^k.
 * @author Gregory Morse
 */
public class A346402 extends RapidRationalSum {

  private A346402(final DirectSequence seq) {
    super(1, 1, -1, k -> new Q(seq.a(k), Z.ONE.shiftLeft(k)));
  }

  /** Construct the sequence. */
  public A346402() {
    this(DirectSequence.create(1, new A089723()));
  }
}
