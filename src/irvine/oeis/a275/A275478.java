package irvine.oeis.a275;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A275478 Least k such that d(n) divides d(n+2^k) (d = A000005).
 * @author Gregory Morse
 */
public class A275478 extends LambdaSequence {

  /** Construct the sequence. */
  public A275478() {
    super(1, n -> {
      final long d = Functions.SIGMA0.l(n);
      int k = 0;
      while (Functions.SIGMA0.l(Z.ONE.shiftLeft(k).add(n)) % d != 0) {
        ++k;
      }
      return Z.valueOf(k);
    });
  }
}
