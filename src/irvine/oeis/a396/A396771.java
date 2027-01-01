package irvine.oeis.a396;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A396771 Second least non-divisor of n.
 * @author Gregory Morse
 */
public class A396771 extends LambdaSequence {

  /** Construct the sequence. */
  public A396771() {
    super(1, n -> {
      long k = 1;
      int count = 0;
      while (count < 2) {
        if (n % ++k != 0) {
          ++count;
        }
      }
      return Z.valueOf(k);
    });
  }
}
