package irvine.oeis.a347;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a005.DoudnaTree;

/**
 * A347381 Distance from n to the nearest common ancestor of n and sigma(n) in the Doudna-tree (A005940).
 * @author Gregory Morse
 */
public class A347381 extends LambdaSequence {

  /** Construct the sequence. */
  public A347381() {
    super(1, n -> {
      final Z v = Z.valueOf(n);
      return Z.valueOf(DoudnaTree.divisorSumDistance(v));
    });
  }
}
