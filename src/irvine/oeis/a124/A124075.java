package irvine.oeis.a124;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A124075 a(n) = 2^(3^(4^...^n)...).
 * @author Georg Fischer
 */
public class A124075 extends LambdaSequence {

  /** Construct the sequence. */
  public A124075() {
    super(2, n -> {
      Z t = Z.valueOf(n);
      for (long k = n - 1; k >= 2; --k) {
        t = Z.valueOf(k).pow(t.longValueExact());
      }
      return t;
    });
  }
}
