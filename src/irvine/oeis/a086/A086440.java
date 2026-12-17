package irvine.oeis.a086;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A086440 Probability of obtaining a run of n consecutive cards of the same color in a deck of 52, denominators.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A086440 extends FiniteSequence {

  /** Construct the sequence. */
  public A086440() {
    super(1, FINITE, new Z[0]);
    final A086438 seq = new A086438();
    for (Z k; (k = seq.next()) != null; ) {
      add(new Q(k, A086438.TOTAL).den());
    }
  }
}
