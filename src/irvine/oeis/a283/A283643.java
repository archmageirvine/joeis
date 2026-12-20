package irvine.oeis.a283;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A283643 The number of n X n real {0,1}-matrices the square of which is the all-ones matrix.
 * @author Gregory Morse
 */
public class A283643 extends LambdaSequence {

  /** Construct the sequence. */
  public A283643() {
    super(1, n -> {
      final long root = Functions.SQRT.l(n);
      return root * root == n ? new A283627().a(root) : Z.ZERO;
    });
  }
}
