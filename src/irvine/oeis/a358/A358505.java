package irvine.oeis.a358;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;
import irvine.oeis.StandardOrderedTree;

/**
 * A358505 Binary encoding of the n-th standard ordered rooted tree.
 * @author Gregory Morse
 */
public class A358505 extends CompositionPartSequence {

  private static Z encode(final Z prefix, final int[] parts) {
    Z code = prefix;
    for (final int part : parts) {
      code = encode(code.multiply2().add(1), StandardOrderedTree.branches(Z.valueOf(part))).multiply2();
    }
    return code;
  }

  /** Construct the sequence. */
  public A358505() {
    super(1, 0, p -> encode(Z.ZERO, p));
  }
}
