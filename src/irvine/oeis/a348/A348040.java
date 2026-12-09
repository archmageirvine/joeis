package irvine.oeis.a348;

import irvine.math.z.Z;
import irvine.oeis.a005.DoudnaTree;
import irvine.oeis.triangle.LambdaArray;

/**
 * A348040 Square array A(n,k) = the length of the common prefix in binary expansions of A156552(n) and A156552(k), read by antidiagonals.
 * read by antidiagonals.
 * @author Gregory Morse
 */
public class A348040 extends LambdaArray {

  /** Construct the sequence. */
  public A348040() {
    super(1, 1, 1, -1, (n, k) -> {
      final Z x = Z.valueOf(n);
      final Z y = Z.valueOf(k);
      return Z.valueOf(DoudnaTree.commonLength(x, y));
    });
  }
}
