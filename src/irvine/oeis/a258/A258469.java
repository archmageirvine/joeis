package irvine.oeis.a258;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A258469 Indices of terms belonging to runs of length 1 in A062234.
 * @author Gregory Morse
 */
public class A258469 extends Sequence1 {

  private final A258383 mLengths = new A258383();
  private Z mIndex = Z.ONE;

  @Override
  public Z next() {
    while (true) {
      final Z start = mIndex;
      final Z length = mLengths.next();
      mIndex = mIndex.add(length);
      if (length.equals(Z.ONE)) {
        return start;
      }
    }
  }
}
