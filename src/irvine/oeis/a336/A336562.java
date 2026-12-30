package irvine.oeis.a336;

import irvine.math.z.Z;
import irvine.oeis.transform.FactorizationStatistic;

/**
 * A336562 Number of pairs sigma(p^x), sigma(q^y) that are not coprime, where p^x and q^y are any two maximal prime power divisors of n, with p &lt; q. a(1) = 0.
 * @author Gregory Morse
 */
public class A336562 extends FactorizationStatistic {

  /** Construct the sequence. */
  public A336562() {
    super(false, fs -> {
      final Z[] s = fs.toZArray();
      long count = 0;
      for (int k = 0; k < s.length; ++k) {
        final Z p = s[k];
        s[k] = p.pow(fs.getExponent(p) + 1).subtract(1).divide(p.subtract(1));
        for (int j = 0; j < k; ++j) {
          if (!s[j].gcd(s[k]).equals(Z.ONE)) {
            ++count;
          }
        }
      }
      return Z.valueOf(count);
    });
  }
}
