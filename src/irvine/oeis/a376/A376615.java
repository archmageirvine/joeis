package irvine.oeis.a376;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A376615 a(n) is the number of iterations that n requires to reach a noninteger under the map x -&gt; x / wt(x), where wt(k) is the binary weight of k (A000120); a(n) = 0 if n is a power of 2.
 * @author Gregory Morse
 */
public class A376615 extends LambdaSequence {

  /** Construct the sequence. */
  public A376615() {
    super(1, n -> {
      long k = n;
      int steps = 0;
      while (Long.bitCount(k) > 1) {
        ++steps;
        if (k % Long.bitCount(k) != 0) {
          break;
        }
        k /= Long.bitCount(k);
      }
      return Z.valueOf(steps);
    });
  }
}
