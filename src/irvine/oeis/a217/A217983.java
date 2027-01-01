package irvine.oeis.a217;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A217983 If n = floor(p/2) * p^e, for some (by necessity unique) prime p and exponent e &gt; 0, then a(n) = p, otherwise a(n) = 1.
 * @author Gregory Morse
 */
public class A217983 extends LambdaSequence {

  /** Construct the sequence. */
  public A217983() {
    super(1, n -> {
      if (n == 1) {
        return Z.ONE;
      }
      final long p = Functions.GPF.l(n);
      long m = n;
      while (m % p == 0) {
        m /= p;
      }
      return m == p / 2 ? Z.valueOf(p) : Z.ONE;
    });
  }
}
