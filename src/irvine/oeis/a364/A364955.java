package irvine.oeis.a364;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a005.DoudnaTree;

/**
 * A364955 a(n) = A252464(n) - A364954(n), where A364954(n) is the length of the common prefix in the binary expansions of A156552(n) and A156552(A163511(n)).
 * expansions of A156552(n) and A156552(A163511(n)).
 * @author Gregory Morse
 */
public class A364955 extends LambdaSequence {

  /** Construct the sequence. */
  public A364955() {
    super(1, n -> {
      final Z v = Z.valueOf(n);
      return Z.valueOf(DoudnaTree.depth(v) - DoudnaTree.prefixLength(DoudnaTree.mirror(v), v));
    });
  }
}
