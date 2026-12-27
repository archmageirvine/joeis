package irvine.oeis.a380;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A380408 a(n) = Sum_{k&gt;=0} floor(n/(2k)!).
 * @author Gregory Morse
 */
public class A380408 extends LambdaSequence {

  /** Construct the sequence. */
  public A380408() {
    super(0, n -> {
      long t = n;
      Z sum = Z.ZERO;
      for (long j = 1; t != 0; j += 2) {
        sum = sum.add(t);
        t /= j * (j + 1);
      }
      return sum;
    });
  }
}
