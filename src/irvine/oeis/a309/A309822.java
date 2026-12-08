package irvine.oeis.a309;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A309822 Digits of the 10-adic integer (123456789/(1-10^9))^(1/7).
 * @author Gregory Morse
 */
public class A309822 extends LambdaSequence {

  /** Construct the sequence. */
  public A309822() {
    super(0, HenselRoot.power(10, 1, Z.valueOf(9), 7, Z.valueOf(-13717421), Z.valueOf(111111111)).digits(0));
  }
}
