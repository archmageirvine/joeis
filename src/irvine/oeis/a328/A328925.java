package irvine.oeis.a328;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a002.A002322;
import irvine.oeis.a118.A118106;

/**
 * A328925 a(n) = A002322(n)/A118106(n); write n = Product_{i=1..t} p_i^e_i, then a(n) = A002322(n)/(lcm_{1&lt;=i,j&lt;=t,i!=j} ord(p_i,p_j^e_j)), where ord(a,r) is the multiplicative order of a modulo r, and A002322 is the Carmichael lambda (usually written as psi).
 * @author Gregory Morse
 */
public class A328925 extends Sequence1 {
  private final A002322 mLambda = new A002322();
  private final A118106 mPeriod = new A118106();

  @Override
  public Z next() {
    return mLambda.next().divide(mPeriod.next());
  }
}
