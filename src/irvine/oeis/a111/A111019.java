package irvine.oeis.a111;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A111019 Indices of Catalan numbers that are == 1 mod 3 (cf. A000108).
 * @author Gregory Morse
 */
public class A111019 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    // Use the difference of adjacent binomials to avoid division modulo 3.
    while (true) {
      ++mN;
      if ((Binomial.binomial(2 * mN, mN, 3) + 3 - Binomial.binomial(2 * mN, mN + 1, 3)) % 3 == 1) {
        return Z.valueOf(mN);
      }
    }
  }
}
