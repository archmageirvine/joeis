package irvine.oeis.a074;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A074233 Numbers whose base-4 and base-5 representations are permutations of the same multiset of digits.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A074233 extends FiniteSequence {

  /** Construct the sequence. */
  public A074233() {
    super(1, FINITE, new Z[0]);
    // For d >= 8, 5^(d-1) > 4^d, so equal lengths are impossible.
    for (int n = 0; n < 16384; ++n) {
      final char[] a = Integer.toString(n, 4).toCharArray();
      final char[] b = Integer.toString(n, 5).toCharArray();
      Arrays.sort(a);
      Arrays.sort(b);
      if (Arrays.equals(a, b)) {
        add(Z.valueOf(n));
      }
    }
  }
}
