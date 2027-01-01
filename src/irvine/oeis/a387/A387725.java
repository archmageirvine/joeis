package irvine.oeis.a387;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a107.A107758;

/**
 * A387725 Number of unitary divisors d of n for which A107758(d) &gt; 2*d, where A107758 is sigma+, multiplicative function with a(p^e) = 1+sigma(p^e).
 * @author Gregory Morse
 */
public class A387725 extends LambdaSequence {

  private static final A107758 SIGMA_PLUS = new A107758();

  /** Construct the sequence. */
  public A387725() {
    super(1, n -> {
      long cnt = 0;
      for (final Z d : Jaguar.factor(n).makeUnitary().divisors()) {
        if (SIGMA_PLUS.a(d).compareTo(d.multiply2()) > 0) {
          ++cnt;
        }
      }
      return Z.valueOf(cnt);
    });
  }
}
