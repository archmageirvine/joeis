package irvine.oeis.a341;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A341489 Third row of A341458.
 * @author Gregory Morse
 */
public class A341489 extends LambdaSequence {

  /** Construct the sequence. */
  public A341489() {
    super(1, n -> A341458.product(Z.THREE, Z.valueOf(n)));
  }
}
