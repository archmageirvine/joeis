package irvine.oeis.a351;

import irvine.oeis.a005.A005940;
import irvine.oeis.a005.DoudnaTree;
import irvine.oeis.triangle.LambdaArray;

/**
 * A351961 Square array A(n,k) = A156552(gcd(A005940(1+n), A005940(1+k))), read by antidiagonals.
 * @author Gregory Morse
 */
public class A351961 extends LambdaArray {

  /** Construct the sequence. */
  public A351961() {
    this(new A005940());
  }

  private A351961(final A005940 doudna) {
    super(0, 0, 0, -1, (n, k) -> DoudnaTree.rank(doudna.a(n + 1L).gcd(doudna.a(k + 1L))));
  }
}
