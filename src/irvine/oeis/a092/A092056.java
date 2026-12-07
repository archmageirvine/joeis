package irvine.oeis.a092;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A092056 Square table read by downward antidiagonals where T(n,k) = binomial(n+2^k-1,n).
 * @author Gregory Morse
 */
public class A092056 extends LambdaArray {

  /** Construct the sequence. */
  public A092056() {
    super(0, (n, k) -> Binomial.binomial(Z.ONE.shiftLeft(k).add(n - 1L), Z.valueOf(n)));
  }
}
