package irvine.oeis.a374;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A374148 Integer part of (2^(n - 1) - 1)*sqrt(3) + 1.
 * @author Gregory Morse
 */
public class A374148 extends LambdaSequence {

  /** Construct the sequence. */
  public A374148() {
    super(0, n -> n == 0 ? Z.ZERO : Z.ONE.shiftLeft(n - 1).subtract(1).square().multiply(3).sqrt().add(1));
  }
}
