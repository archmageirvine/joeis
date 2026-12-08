package irvine.oeis.a364;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a005.DoudnaTree;

/**
 * A364954 The length of the common prefix in the binary expansions of A156552(n) and A156552(A163511(n)).
 * @author Gregory Morse
 */
public class A364954 extends LambdaSequence {

  /** Construct the sequence. */
  public A364954() {
    super(1, n -> {
      final Z v = Z.valueOf(n);
      return Z.valueOf(DoudnaTree.prefixLength(DoudnaTree.mirror(v), v));
    });
  }
}
