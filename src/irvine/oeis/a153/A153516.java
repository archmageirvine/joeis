package irvine.oeis.a153;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A153516 Triangle T(n,k,p,q,j) = T(n-1,k,p,q,j) + T(n-1,k-1,p,q,j) + (p*j+q)*prime(j)*T(n-2,k-1,p,q,j) with T(2,k,p,q,j) = prime(j) and (p,q,j) = (0,1,2), read by rows.
 * @author Gregory Morse
 */
public class A153516 extends Triangle {

  private final Z mPrime;
  private final Z mWeight;

  protected A153516(final int p, final int q, final int j) {
    setOffset(1);
    mPrime = Functions.PRIME.z(j);
    mWeight = mPrime.multiply((long) p * j + q);
  }

  /** Construct the sequence. */
  public A153516() {
    this(0, 1, 2);
  }

  @Override
  public Z compute(final int n, final int k) {
    if (n == 1) {
      return mPrime;
    }
    if (k == 0 || k == n) {
      return Z.TWO;
    }
    if (n == 2) {
      return mPrime.square().multiply2().subtract(4);
    }
    if (n == 3) {
      return mPrime.pow(3).subtract(2);
    }
    return get(n - 1, k).add(get(n - 1, k - 1)).add(get(n - 2, k - 1).multiply(mWeight));
  }
}
