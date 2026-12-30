package irvine.oeis.a242;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.a006.A006277;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A242724 Decimal expansion of a constant associated with self-generating continued fractions and Cahen's constant.
 * @author Gregory Morse
 */
public class A242724 extends RapidRationalSum {

  private A242724(final DirectSequence terms) {
    super(0, 0, 3, k -> new Q(Z.NEG_ONE.pow(k), terms.a(k).multiply(terms.a(k + 1))));
  }

  /** Construct the sequence. */
  public A242724() {
    this(DirectSequence.create(0, new A006277()));
  }
}
