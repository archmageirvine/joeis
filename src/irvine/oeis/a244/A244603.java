package irvine.oeis.a244;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.FiniteSequence;

/**
 * A244603 Least number k such that n^k contains the digit n n times.
 * @author Georg Fischer, Gregory Morse
 */
public class A244603 extends FiniteSequence {

  A244603(final int offset, final boolean transpose) {
    super(offset, FINITE, new Z[0]);
    for (int n = offset; n < 10; ++n) {
      int k = 1;
      while (ZUtils.digitCounts(transpose ? Z.valueOf(k).pow(n) : Z.valueOf(n).pow(k), 10)[n] != n) {
        ++k;
      }
      add(Z.valueOf(k));
    }
  }

  /** Construct the sequence. */
  public A244603() {
    this(1, false);
  }
}
