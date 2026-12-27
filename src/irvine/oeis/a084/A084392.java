package irvine.oeis.a084;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A084392 For k not divisible by 10, let f(k) be the number obtained by moving the last digit of k to the front. Then a(n) is the smallest k &gt; 0, made of nonzero digits, such that for all 1 &lt;= i &lt; n, i+1 divides f^i(k).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A084392 extends FiniteSequence {

  /** Construct the sequence. */
  public A084392() {
    super(1, FINITE, new Z[0]);
    // No rotation is divisible by 10.
    int n = 1;
    for (int k = 1; n < 10; ++k) {
      if (String.valueOf(k).indexOf('0') < 0) {
        final int power = Z.TEN.pow(Functions.DIGIT_LENGTH.i(k) - 1).intValueExact();
        int t = k;
        for (int d = 1; d < 10 && t % d == 0; ++d) {
          if (d == n) {
            add(Z.valueOf(k));
            ++n;
          }
          t = t / 10 + t % 10 * power;
        }
      }
    }
  }
}
