package irvine.oeis.a341;

import irvine.oeis.a005.A005940;
import irvine.oeis.a005.DoudnaTree;
import irvine.oeis.triangle.LambdaArray;

/**
 * A341520 Square array A(n,k) = A156552(A005940(1+n)*A005940(1+k)), read by antidiagonals.
 * @author Gregory Morse
 */
public class A341520 extends LambdaArray {

  /** Construct the sequence. */
  public A341520() {
    this(new A005940());
  }

  private A341520(final A005940 doudna) {
    super(0, 0, 0, -1, (n, k) -> DoudnaTree.rank(doudna.a(n + 1L).multiply(doudna.a(k + 1L))));
  }
}
