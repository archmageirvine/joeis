package irvine.oeis.a348;

import irvine.math.z.Z;
import irvine.oeis.a005.DoudnaTree;
import irvine.oeis.triangle.LambdaArray;

/**
 * A348041 Square array read by antidiagonals. A(n,k) is the nearest common ancestor of n and k in the Doudna tree (A005940).
 * (A005940).
 * @author Gregory Morse
 */
public class A348041 extends LambdaArray {

  /** Construct the sequence. */
  public A348041() {
    super(1, 1, 1, -1, (n, k) -> {
      final Z x = Z.valueOf(n);
      final Z y = Z.valueOf(k);
      return DoudnaTree.ancestor(x, y);
    });
  }
}
