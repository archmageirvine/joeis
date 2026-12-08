package irvine.oeis.a348;

import irvine.math.z.Z;
import irvine.oeis.a005.DoudnaTree;
import irvine.oeis.triangle.LambdaArray;

/**
 * A348042 Square array A(n,k) = the nearest common ancestor of n, k and n*k in Doudna tree (A005940).
 * @author Gregory Morse
 */
public class A348042 extends LambdaArray {

  /** Construct the sequence. */
  public A348042() {
    super(1, 1, 1, -1, (n, k) -> {
      final Z x = Z.valueOf(n);
      final Z y = Z.valueOf(k);
      return DoudnaTree.ancestor(DoudnaTree.ancestor(x, y), x.multiply(y));
    });
  }
}
