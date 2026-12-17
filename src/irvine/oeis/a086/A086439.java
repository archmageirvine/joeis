package irvine.oeis.a086;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A086439 Probability of obtaining a run of n consecutive cards of the same color in a deck of 52, numerators.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A086439 extends FiniteSequence {

  /** Construct the sequence. */
  public A086439() {
    super(1, FINITE, new Z[0]);
    final A086438 seq = new A086438();
    for (Z k; (k = seq.next()) != null; ) {
      add(new Q(k, A086438.TOTAL).num());
    }
  }
}
