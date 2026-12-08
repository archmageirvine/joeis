package irvine.oeis.a356;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a005.DoudnaTree;

/**
 * A356156 The nearest common ancestor of n and gcd(n, sigma(n)) in the Doudna tree (A005940).
 * @author Gregory Morse
 */
public class A356156 extends LambdaSequence {

  /** Construct the sequence. */
  public A356156() {
    super(1, n -> {
      final Z v = Z.valueOf(n);
      return DoudnaTree.ancestor(v, v.gcd(Functions.SIGMA1.z(v)));
    });
  }
}
