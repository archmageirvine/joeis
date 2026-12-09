package irvine.oeis.a341;

import irvine.math.z.Z;
import irvine.oeis.a005.A005940;
import irvine.oeis.a005.DoudnaTree;
import irvine.oeis.triangle.LambdaArray;

/**
 * A341510 Symmetric square array A(n,k) = A005940(1+A156552(n)+A156552(k)), read by antidiagonals starting with A(1,1).
 * A(1,1).
 * @author Gregory Morse
 */
public class A341510 extends LambdaArray {

  /** Construct the sequence. */
  public A341510() {
    this(new A005940());
  }

  private A341510(final A005940 doudna) {
    super(1, 1, 1, -1, (n, k) -> doudna.a(DoudnaTree.rank(Z.valueOf(n)).add(DoudnaTree.rank(Z.valueOf(k))).add(1)));
  }
}
