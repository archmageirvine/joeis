package irvine.oeis.a348;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a005.DoudnaTree;

/**
 * A348044 The nearest common ancestor of n and n^2 in the Doudna tree (A005940).
 * @author Gregory Morse
 */
public class A348044 extends LambdaSequence {

  /** Construct the sequence. */
  public A348044() {
    super(1, n -> {
      final Z v = Z.valueOf(n);
      return DoudnaTree.ancestor(v, v.square());
    });
  }
}
