package irvine.oeis.a093;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A093914 a(1) = 1; for n &gt; 1, a(n) = curling number of (b(1),...,b(n-1)), where b() = Thue-Morse sequence A010060 (with offset changed to 1).
 * @author Gregory Morse
 */
public class A093914 extends Sequence1 {

  private final StringBuilder mWord = new StringBuilder();

  @Override
  public Z next() {
    final int n = mWord.length();
    mWord.append(Functions.THUE_MORSE.i(n));
    // The overlap-free Thue-Morse word contains no cubes.
    for (int d = 1; d <= n / 2; ++d) {
      int i = n - 1;
      while (i >= n - d && mWord.charAt(i) == mWord.charAt(i - d)) {
        --i;
      }
      if (i < n - d) {
        return Z.TWO;
      }
    }
    return Z.ONE;
  }
}
