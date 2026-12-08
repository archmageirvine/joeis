package irvine.oeis.a133;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A133502 A133501(n) + 1.
 * @author Gregory Morse
 */
public class A133502 extends LambdaSequence {

  /** Construct the sequence. */
  public A133502() {
    super(0, n -> Z.valueOf(1L + A133500.steps(Z.valueOf(n))));
  }
}
