package irvine.oeis.a225;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A225456 10-adic integer x such that x^9 = 3.
 * @author Gregory Morse
 */
public class A225456 extends LambdaSequence {

  /** Construct the sequence. */
  public A225456() {
    super(0, HenselRoot.power(10, 1, Z.valueOf(3), 9, Z.valueOf(3), Z.valueOf(1)).digits(0));
  }
}
