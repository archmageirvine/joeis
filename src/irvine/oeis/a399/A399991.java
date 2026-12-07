package irvine.oeis.a399;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A399991 Odd numbers k &gt; 1, not divisible by 3, such that gcd{p-1 : p prime, p | k} = 2.
 * @author Sean A. Irvine
 */
public class A399991 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A399991() {
    super(1, 35, 2, k -> {
      if (k % 3 == 0) {
        return false;
      }
      Z g = null;
      for (Z p : Jaguar.factor(k).toZArray()) {
        g = g == null ? p.subtract(1) : g.gcd(p.subtract(1));
      }
      return g.equals(Z.TWO);
    });
  }
}
