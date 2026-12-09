package irvine.oeis.a143;

import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A143983 Triangle T(n,k), n&gt;=1, 1&lt;=k&lt;=n, read by rows, where sequence a_k of column k has a_k(0)=1, followed by (k-1)-fold 0 and a_k(n) shifts k places down under binomial transform.
 * followed by (k-1)-fold 0 and a_k(n) shifts k places down under binomial transform.
 * @author Gregory Morse
 */
public class A143983 extends Triangle {

  /** Construct the sequence. */
  public A143983() {
    super(1);
  }

  @Override
  protected Z compute(final int n, final int k) {
    // The j=0 summand is 1, and all other nonzero terms have j >= k+1.
    return Integers.SINGLETON.sum(k + 1, n - k, j -> Binomial.binomial(n - k, j).multiply(get(j.intValue() - 1, k))).add(1);
  }
}
