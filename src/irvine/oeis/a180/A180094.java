package irvine.oeis.a180;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A180094 Number of steps to reach 0 or 1, starting with n and applying the map k -&gt; (number of 1's in binary expansion of k) repeatedly.
 * @author Gregory Morse
 */
public class A180094 extends LambdaSequence {

  /** Construct the sequence. */
  public A180094() {
    super(0, n -> {
      long k = n;
      int steps = 0;
      while (k > 1) {
        k = Long.bitCount(k);
        ++steps;
      }
      return Z.valueOf(steps);
    });
  }
}
