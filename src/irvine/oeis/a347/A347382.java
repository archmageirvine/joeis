package irvine.oeis.a347;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a005.DoudnaTree;

/**
 * A347382 a(n) = A252464(n) - A252464(A000593(n)).
 * @author Gregory Morse
 */
public class A347382 extends LambdaSequence {

  /** Construct the sequence. */
  public A347382() {
    super(1, n -> {
      final Z v = Z.valueOf(n);
      return Z.valueOf(DoudnaTree.depth(v) - DoudnaTree.depth(Functions.SIGMA1.z(v.makeOdd())));
    });
  }
}
