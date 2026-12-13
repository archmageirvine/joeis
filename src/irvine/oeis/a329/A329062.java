package irvine.oeis.a329;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a328.A328925;

/**
 * A329062 Numbers k that are not prime powers (i.e., not in A000961) such that A328925(k) &gt; 1; numbers k such that if we write k = Product_{i=1..t} p_i^e_i , then t &gt; 1, and lcm_{1&lt;=i,j&lt;=t, i!=j} ord(p_i,p_j^e_j) &lt; A002322(k), where ord(a,r) is the multiplicative order of a modulo r, and A002322 is the Carmichael lambda (usually written as psi).
 * @author Gregory Morse
 */
public class A329062 extends Sequence1 {
  private final A328925 mIndex = new A328925();
  private long mN = 0;

  @Override
  public Z next() {
    while (true) {
      ++mN;
      if (!mIndex.next().isOne() && Functions.OMEGA.i(mN) > 1) {
        return Z.valueOf(mN);
      }
    }
  }
}
