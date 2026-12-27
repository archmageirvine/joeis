package irvine.oeis.a282;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A282839 Numbers that are equal to the sum of descending numbers raised to their digits' powers.
 * @author Georg Fischer, Gregory Morse
 */
public class A282839 extends FiniteSequence {

  private void search(final long[] max, final int d, final long place, final long prefix, final long sum) {
    if (d == 0) {
      add(Z.valueOf(prefix));
      return;
    }
    long power = 1;
    for (int digit = 0; digit < 10; ++digit) {
      final long n = prefix + digit * place;
      final long s = sum + power;
      if (n != 0 && n <= s + max[d - 1] && s < n + place) {
        search(max, d - 1, place / 10, n, s);
      }
      power *= d;
    }
  }

  /** Construct the sequence. */
  public A282839() {
    super(1, FINITE, new Z[0]);
    // For d >= 12 digits the sum is at most d^10 < 10^(d-1).
    final long[] max = new long[12];
    long place = 1;
    for (int d = 1; d < max.length; ++d) {
      max[d] = max[d - 1] + Z.valueOf(d).pow(9).longValueExact();
      search(max, d, place, 0, 0);
      place *= 10;
    }
  }
}
