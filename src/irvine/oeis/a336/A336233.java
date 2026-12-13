package irvine.oeis.a336;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A336233 a(n) is the player who has highest winning probability in the "Random Josephus Game" with n players.
 * @author Gregory Morse
 */
public class A336233 extends Sequence1 {

  // Number of histories won by each seat, with common denominator (n-1)!.
  private Z[] mWins = {};

  @Override
  public Z next() {
    final int n = mWins.length;
    final Z[] wins = new Z[n + 1];
    wins[0] = n == 0 ? Z.ONE : mWins[n - 1].multiply(n);
    int best = 0;
    for (int i = 1; i <= n; ++i) {
      // The removed player is after seat i, or before it; respectively i-1 or i-2 survives.
      wins[i] = mWins[i - 1].multiply(n - i);
      if (i > 1) {
        wins[i] = wins[i].add(mWins[i - 2].multiply(i - 1));
      }
      if (wins[i].compareTo(wins[best]) >= 0) {
        best = i;
      }
    }
    mWins = wins;
    return Z.valueOf(best + 1);
  }
}
