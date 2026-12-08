package irvine.oeis.a225;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A225404 10-adic integer x such that x^3 == 3 mod 10^n for all n.
 * @author Gregory Morse
 */
public class A225404 extends LambdaSequence {

  /** Construct the sequence. */
  public A225404() {
    super(1, HenselRoot.power(10, 1, Z.valueOf(7), 3, Z.valueOf(3), Z.valueOf(1)).digits(1));
  }
}
