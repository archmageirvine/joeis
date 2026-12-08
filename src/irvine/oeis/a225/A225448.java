package irvine.oeis.a225;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A225448 10-adic integer x such that x^7 = -7.
 * @author Gregory Morse
 */
public class A225448 extends LambdaSequence {

  /** Construct the sequence. */
  public A225448() {
    super(0, HenselRoot.power(10, 1, Z.valueOf(7), 7, Z.valueOf(-7), Z.valueOf(1)).digits(0));
  }
}
