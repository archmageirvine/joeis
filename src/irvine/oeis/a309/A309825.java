package irvine.oeis.a309;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A309825 Digits of the 10-adic integer (2345678987654321/(1-10^16))^(1/7).
 * @author Gregory Morse
 */
public class A309825 extends LambdaSequence {

  /** Construct the sequence. */
  public A309825() {
    super(0, HenselRoot.power(10, 1, Z.valueOf(1), 7, Z.valueOf(-211111111), Z.valueOf(900000009)).digits(0));
  }
}
