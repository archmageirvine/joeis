package irvine.oeis.a109;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A109632 In the game of bridge, a(n) is the penalty for going down n tricks in a vulnerable, doubled contract.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A109632 extends FiniteSequence {

  /**
   * Construct the sequence.
   * @param vulnerable vulnerability of declarer
   */
  protected A109632(final boolean vulnerable) {
    super(1, FINITE, new Z[0]);
    for (int n = 1; n <= 13; ++n) {
      final int penalty = vulnerable ? 300 * n - 100 : Math.max(200 * n - 100, 300 * n - 400);
      add(Z.valueOf(penalty));
    }
  }

  /** Construct the sequence. */
  public A109632() {
    this(true);
  }
}
