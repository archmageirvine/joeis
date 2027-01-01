package irvine.oeis.a089;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A089955 Number of embedded Fibonacci numbers within the n-th Fibonacci number.
 * @author Gregory Morse
 */
public class A089955 extends LambdaSequence {

  /** Construct the sequence. */
  public A089955() {
    super(1, n -> {
      final String s = Functions.FIBONACCI.z(n).toString();
      long count = 0;
      for (int k = 2; k < n; ++k) {
        final String t = Functions.FIBONACCI.z(k).toString();
        int i = -1;
        while ((i = s.indexOf(t, i + 1)) >= 0) {
          ++count;
        }
      }
      return Z.valueOf(count);
    });
  }
}
