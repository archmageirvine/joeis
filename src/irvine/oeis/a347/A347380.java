package irvine.oeis.a347;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a005.DoudnaTree;

/**
 * A347380 Length of the common prefix in the binary expansions of A156552(n) and A332221(n) = A156552(sigma(n)).
 * @author Gregory Morse
 */
public class A347380 extends LambdaSequence {

  /** Construct the sequence. */
  public A347380() {
    super(1, n -> {
      final Z v = Z.valueOf(n);
      return Z.valueOf(DoudnaTree.commonLength(v, Functions.SIGMA1.z(v)));
    });
  }
}
