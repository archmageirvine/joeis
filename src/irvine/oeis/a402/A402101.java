package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A402101 Number of ways to earn a score of 1.5*n on the AMC 10 or AMC 12, distinct up to the number of questions answered correctly, left blank, or answered incorrectly. See comments.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A402101 extends FiniteSequence {

  /** Construct the sequence. */
  public A402101() {
    super(0, FINITE, new Z[0]);
    final int[] ways = new int[101];
    for (int correct = 0; correct <= 25; ++correct) {
      for (int blank = 0; blank <= 25 - correct; ++blank) {
        ++ways[4 * correct + blank];
      }
    }
    for (final int count : ways) {
      add(Z.valueOf(count));
    }
  }
}
