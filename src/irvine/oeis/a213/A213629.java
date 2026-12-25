package irvine.oeis.a213;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A213629 In binary representation: T(n,k) = number of (possibly overlapping) occurrences of k in n, triangle read by rows, 1&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A213629 extends Triangle {

  /** Construct the sequence. */
  public A213629() {
    super(1);
  }

  @Override
  protected Z compute(final int n, final int k) {
    final String word = Integer.toBinaryString(n + 1);
    final String pattern = Integer.toBinaryString(k + 1);
    int count = 0;
    for (int i = word.indexOf(pattern); i >= 0; i = word.indexOf(pattern, i + 1)) {
      ++count;
    }
    return Z.valueOf(count);
  }
}
