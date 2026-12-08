package irvine.oeis.a356;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a005.DoudnaTree;

/**
 * A356157 The nearest common ancestor of sigma(n) and gcd(n, sigma(n)) in the Doudna tree (A005940).
 * @author Gregory Morse
 */
public class A356157 extends LambdaSequence {

  /** Construct the sequence. */
  public A356157() {
    super(1, n -> {
      final Z v = Z.valueOf(n);
      final Z s = Functions.SIGMA1.z(v);
      return DoudnaTree.ancestor(s, v.gcd(s));
    });
  }
}
