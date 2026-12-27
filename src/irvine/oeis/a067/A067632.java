package irvine.oeis.a067;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A067632 n(n+180) is a square.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A067632 extends FiniteSequence {

  /** Construct the sequence. */
  public A067632() {
    super(0, FINITE, new Z[0]);
    // (n + 90 - m)(n + 90 + m) = 90^2 bounds |n + 90| by (90^2 + 1)/2.
    for (int k = -4050; k <= 4050; ++k) {
      final int square = k * k - 90 * 90;
      if (square >= 0 && Z.valueOf(square).isSquare()) {
        add(Z.valueOf(k - 90));
      }
    }
  }
}
