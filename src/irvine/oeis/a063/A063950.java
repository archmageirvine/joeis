package irvine.oeis.a063;

import java.util.ArrayList;
import java.util.List;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A063950 Of course every number is the sum of 4 squares; these are the numbers not of the form 4m+2 such that the first square can be taken to be any positive square &lt; n.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A063950 extends FiniteSequence {

  private static boolean accepts(final int n, final int start) {
    for (int k = start; k * k < n; ++k) {
      if (Predicates.SUM_OF_4_SQUARES.is(n - k * k)) {
        return false;
      }
    }
    return true;
  }

  static List<Z> terms(final int start, final boolean odd) {
    // For odd n > 32^2 we can force n-k^2 to require four squares:
    // use k=2,4 for n=3,7 mod 8, respectively. For n=5,1 mod 8,
    // take k^2 = n-28 mod 32 or n-112 mod 128, respectively
    // (the odd squares up to 31^2 cover every 1 mod 8 residue mod 128).
    // For n divisible by 8 take k=1; for n=4m with m odd double m's witness.
    final List<Z> res = new ArrayList<>();
    for (int n = odd ? 1 : 0; n <= 4 * 32 * 32; n += odd ? 2 : 1) {
      if (n % 4 != 2 && accepts(n, start)) {
        res.add(Z.valueOf(n));
      }
    }
    return res;
  }

  /** Construct the sequence. */
  public A063950() {
    super(1, FINITE, terms(1, false));
  }
}
