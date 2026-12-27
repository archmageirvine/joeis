package irvine.oeis.a225;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A225443 Digits of the 10-adic integer (-1/9)^(1/7).
 * @author Gregory Morse
 */
public class A225443 extends LambdaSequence {

  /** Construct the sequence. */
  public A225443() {
    super(0, HenselRoot.power(10, 1, Z.ONE, 7, Z.NEG_ONE, Z.NINE).digits(0));
  }
}
