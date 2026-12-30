package irvine.oeis.a323;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A323192 Numbers x such that the binary complement of x is larger than the binary complement of x^2: A035327(x) &gt; A035327(x^2).
 * @author Gregory Morse
 */
public class A323192 extends Sequence1 {

  private int mWidth = 0;

  @Override
  public Z next() {
    while (true) {
      // Only the largest integer below the square root of the next
      // power of two can qualify. Even powers give complement zero for x.
      final Z limit = Z.ONE.shiftLeft(2L * ++mWidth - 1);
      final Z x = limit.sqrt();
      if (Z.ONE.shiftLeft(mWidth).subtract(x).compareTo(limit.subtract(x.square())) > 0) {
        return x;
      }
    }
  }
}
