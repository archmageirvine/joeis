package irvine.oeis.a285;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A285038 a(n) = least k such that k*n belongs to A120383.
 * @author Gregory Morse
 */
public class A285038 extends LambdaSequence {

  /** Construct the sequence. */
  public A285038() {
    super(1, n -> {
      Z m = Z.valueOf(n);
      Z prev;
      do {
        prev = m;
        for (final Z p : Jaguar.factor(prev).toZArray()) {
          m = m.lcm(Functions.PRIME_PI.z(p));
        }
      } while (!m.equals(prev));
      return m.divide(n);
    });
  }
}
