package irvine.oeis.a225;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A225447 10-adic integer x such that x^7 = -3.
 * @author Gregory Morse
 */
public class A225447 extends LambdaSequence {

  /** Construct the sequence. */
  public A225447() {
    super(0, HenselRoot.power(10, 1, Z.valueOf(3), 7, Z.valueOf(-3), Z.valueOf(1)).digits(0));
  }
}
