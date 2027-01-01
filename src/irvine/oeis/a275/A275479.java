package irvine.oeis.a275;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A275479 Least positive k such that d(n) divides d(n+k) (d = A000005).
 * @author Gregory Morse
 */
public class A275479 extends LambdaSequence {

  /** Construct the sequence. */
  public A275479() {
    super(1, n -> {
      final long d = Functions.SIGMA0.l(n);
      long k = 1;
      while (Functions.SIGMA0.l(n + k) % d != 0) {
        ++k;
      }
      return Z.valueOf(k);
    });
  }
}
