package irvine.oeis.a118;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A118269 See sequence A118268 for description.
 * @author Gregory Morse
 */
public class A118269 extends Sequence0 {

  protected final StringBuilder mDigits = new StringBuilder();
  private int mN = -1;

  @Override
  public Z next() {
    final String pattern = Integer.toBinaryString(++mN);
    int count = mN == 0 ? 1 : 0;
    // The published tables count nonoverlapping occurrences.
    for (int k = mDigits.indexOf(pattern); k >= 0; k = mDigits.indexOf(pattern, k + pattern.length())) {
      ++count;
    }
    mDigits.append(Integer.toBinaryString(count));
    return Z.valueOf(count);
  }
}
