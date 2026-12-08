package irvine.oeis.a364;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a005.DoudnaTree;

/**
 * A364569 Length of the common prefix in the binary expansions of A156552(n) and n-1 [= A156552(A005940(n))].
 * @author Gregory Morse
 */
public class A364569 extends LambdaSequence {

  /** Construct the sequence. */
  public A364569() {
    super(1, n -> {
      final Z v = Z.valueOf(n);
      return Z.valueOf(DoudnaTree.prefixLength(v.subtract(1), v));
    });
  }
}
