package irvine.oeis.a336;

import irvine.oeis.LambdaSequence;
import irvine.oeis.base.DigitEdits;

/**
 * A336956 For any number n whose set of nonzero decimal digits is { d_0, ..., d_k } (with d_0 &lt; ... &lt; d_k), a(n) is obtained by replacing in the decimal representation of n each nonzero digit d_m by d_{k-m} for m = 0..k.
 * @author Gregory Morse
 */
public class A336956 extends LambdaSequence {

  /** Construct the sequence. */
  public A336956() {
    super(0, n -> {
      final boolean[] used = new boolean[10];
      final String s = Long.toString(n);
      for (int k = 0; k < s.length(); ++k) {
        used[s.charAt(k) - '0'] = true;
      }
      final int[] reversed = new int[10];
      int high = 9;
      for (int d = 1; d < 10; ++d) {
        if (used[d]) {
          while (!used[high]) {
            --high;
          }
          reversed[d] = high--;
        }
      }
      return DigitEdits.edit(n, c -> '0' + reversed[c - '0']);
    });
  }
}
