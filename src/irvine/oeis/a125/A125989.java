package irvine.oeis.a125;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A125989 Sum of heights of 10's in binary expansion of n.
 * @author Gregory Morse
 */
public class A125989 extends LambdaSequence {

  /** Construct the sequence. */
  public A125989() {
    super(0, n -> {
      long height = 0;
      long sum = 0;
      for (long k = n; k != 0; k >>>= 1) {
        height += (k & 1) == 0 ? 1 : -1;
        if ((k & 3) == 2) {
          sum += height;
        }
      }
      return Z.valueOf(sum);
    });
  }
}
