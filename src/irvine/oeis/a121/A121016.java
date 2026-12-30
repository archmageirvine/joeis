package irvine.oeis.a121;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A121016 Numbers whose binary expansion is properly periodic.
 * @author Gregory Morse
 */
public class A121016 extends Sequence1 {

  private final TreeSet<Z> mValues = new TreeSet<>();
  private int mWidth = 1;

  @Override
  public Z next() {
    if (mValues.isEmpty()) {
      final Z mask = Z.ONE.shiftLeft(++mWidth).subtract(1);
      for (int d = 1; d <= mWidth / 2; ++d) {
        if (mWidth % d == 0) {
          final Z limit = Z.ONE.shiftLeft(d);
          final Z step = mask.divide(limit.subtract(1));
          for (Z k = limit.shiftRight(1); k.compareTo(limit) < 0; k = k.add(1)) {
            mValues.add(step.multiply(k));
          }
        }
      }
    }
    return mValues.pollFirst();
  }
}
