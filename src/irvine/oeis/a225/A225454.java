package irvine.oeis.a225;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A225454 10-adic integer x such that x^9 = -1/3.
 * @author Gregory Morse
 */
public class A225454 extends LambdaSequence {

  /** Construct the sequence. */
  public A225454() {
    super(0, HenselRoot.power(10, 1, Z.valueOf(3), 9, Z.valueOf(-1), Z.valueOf(3)).digits(0));
  }
}
