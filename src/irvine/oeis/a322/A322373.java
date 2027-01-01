package irvine.oeis.a322;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A322373 Let d_i be the i-th divisor of n. Then a(n) is the largest k such that gcd(d_k, ..., d_tau(n)) = 1.
 * @author Gregory Morse
 */
public class A322373 extends LambdaSequence {

  /** Construct the sequence. */
  public A322373() {
    super(1, n -> {
      final Z[] d = Jaguar.factor(n).divisorsSorted();
      Z gcd = Z.ZERO;
      for (int k = d.length - 1; ; --k) {
        gcd = gcd.gcd(d[k]);
        if (Z.ONE.equals(gcd)) {
          return Z.valueOf(k + 1);
        }
      }
    });
  }
}
