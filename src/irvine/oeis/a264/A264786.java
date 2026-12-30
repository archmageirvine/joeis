package irvine.oeis.a264;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A264786 Let { d_1, d_2, ..., d_k } be the divisors of n. Then a(n) = d_k^1 + d_(k-1)^2 + ... + d_1^k.
 * @author Gregory Morse
 */
public class A264786 extends LambdaSequence {

  /** Construct the sequence. */
  public A264786() {
    super(1, n -> {
      final Z[] d = Jaguar.factor(n).divisorsSorted();
      Z sum = Z.ZERO;
      for (int k = 0; k < d.length; ++k) {
        sum = sum.add(d[k].pow(d.length - k));
      }
      return sum;
    });
  }
}
