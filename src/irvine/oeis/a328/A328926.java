package irvine.oeis.a328;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A328926 Numbers k such that A328925(k) = 1; numbers k such that if we write k = Product_{i=1..t} p_i^e_i, then lcm_{1&lt;=i,j&lt;=t,i!=j} ord(p_i,p_j^e_j) = A002322(k), where ord(a,r) is the multiplicative order of a modulo r, and A002322 is the Carmichael lambda (usually written as psi).
 * @author Gregory Morse
 */
public class A328926 extends Sequence1 {
  private final A328925 mIndex = new A328925();
  private long mN = 0;

  @Override
  public Z next() {
    while (true) {
      ++mN;
      if (mIndex.next().isOne()) {
        return Z.valueOf(mN);
      }
    }
  }
}
