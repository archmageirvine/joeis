package irvine.oeis.a309;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A309777 Number of ways of being dealt an n-point Bridge hand.
 * @author Georg Fischer, Gregory Morse
 */
public class A309777 extends FiniteSequence {

  /** Construct the sequence. */
  public A309777() {
    super(0, FINITE, new Z[0]);
    final int[][] hands = new int[14][41];
    hands[0][0] = 1;
    for (int card = 0; card < 16; ++card) {
      final int points = 1 + card / 4;
      for (int k = 13; k > 0; --k) {
        for (int n = points; n <= 40; ++n) {
          hands[k][n] += hands[k - 1][n - points];
        }
      }
    }
    for (int n = 0; n <= 37; ++n) {
      int count = 0;
      for (final int[] row : hands) {
        count += row[n];
      }
      add(Z.valueOf(count));
    }
  }
}
