package irvine.oeis.a110;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A110743 Smallest prime beginning with n reversed.
 * @author Gregory Morse
 */
public class A110743 extends LambdaSequence {

  /** Construct the sequence. */
  public A110743() {
    super(1, n -> {
      Z lo = Functions.REVERSE.z(n);
      Z hi = lo.add(1);
      while (true) {
        final Z p = Functions.NEXT_PRIME.z(lo.subtract(1));
        if (p.compareTo(hi) < 0) {
          return p;
        }
        lo = lo.multiply(10);
        hi = hi.multiply(10);
      }
    });
  }
}
