package irvine.oeis.a358;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;
import irvine.oeis.StandardOrderedTree;

/**
 * A358506 Matula-Goebel number of the n-th standard ordered rooted tree.
 * @author Gregory Morse
 */
public class A358506 extends CompositionPartSequence {

  private static Z matula(final int[] parts) {
    Z product = Z.ONE;
    for (final int part : parts) {
      product = product.multiply(Functions.PRIME.z(matula(StandardOrderedTree.branches(Z.valueOf(part)))));
    }
    return product;
  }

  /** Construct the sequence. */
  public A358506() {
    super(1, 0, A358506::matula);
  }
}
