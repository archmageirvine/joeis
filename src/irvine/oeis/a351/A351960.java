package irvine.oeis.a351;

import irvine.oeis.a005.A005940;
import irvine.oeis.a005.DoudnaTree;
import irvine.oeis.triangle.LambdaArray;

/**
 * A351960 Square array A(n,k) = A156552(A005940(1+n) + A005940(1+k)), read by antidiagonals.
 * @author Gregory Morse
 */
public class A351960 extends LambdaArray {

  /** Construct the sequence. */
  public A351960() {
    this(new A005940());
  }

  private A351960(final A005940 doudna) {
    super(0, 0, 0, -1, (n, k) -> DoudnaTree.rank(doudna.a(n + 1L).add(doudna.a(k + 1L))));
  }
}
