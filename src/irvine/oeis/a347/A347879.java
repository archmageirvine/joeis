package irvine.oeis.a347;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a005.DoudnaTree;

/**
 * A347879 The nearest common ancestor of n and sigma(n) in the Doudna tree (A005940).
 * @author Gregory Morse
 */
public class A347879 extends LambdaSequence {

  /** Construct the sequence. */
  public A347879() {
    super(1, n -> {
      final Z v = Z.valueOf(n);
      return DoudnaTree.ancestor(v, Functions.SIGMA1.z(v));
    });
  }
}
