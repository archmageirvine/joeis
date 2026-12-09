package irvine.oeis.a364;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a005.DoudnaTree;

/**
 * A364570 a(n) = A252464(n) - A364569(n), where A364569(n) is the length of the common prefix in the binary expansions of A156552(n) and n-1 [= A156552(A005940(n))].
 * expansions of A156552(n) and n-1 [= A156552(A005940(n))].
 * @author Gregory Morse
 */
public class A364570 extends LambdaSequence {

  /** Construct the sequence. */
  public A364570() {
    super(1, n -> {
      final Z v = Z.valueOf(n);
      return Z.valueOf(DoudnaTree.depth(v) - DoudnaTree.prefixLength(v.subtract(1), v));
    });
  }
}
