package irvine.oeis.a266;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A266998 Number of iterations of the map "n -&gt; sum of the triangular numbers whose indices are the digits of n" needed to reach 1.
 * @author Gregory Morse
 */
public class A266998 extends LambdaSequence {

  /** Construct the sequence. */
  public A266998() {
    super(1, n -> {
      long k = n;
      long count = 0;
      while (k != 1) {
        long sum = 0;
        while (k > 0) {
          sum += Functions.TRIANGULAR.l(k % 10);
          k /= 10;
        }
        k = sum;
        ++count;
      }
      return Z.valueOf(count);
    });
  }
}
