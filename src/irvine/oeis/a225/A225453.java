package irvine.oeis.a225;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A225453 10-adic integer x such that x^9 = -7/9.
 * @author Gregory Morse
 */
public class A225453 extends LambdaSequence {

  /** Construct the sequence. */
  public A225453() {
    super(0, HenselRoot.power(10, 1, Z.valueOf(7), 9, Z.valueOf(-7), Z.valueOf(9)).digits(0));
  }
}
