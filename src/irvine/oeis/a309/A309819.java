package irvine.oeis.a309;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A309819 Digits of the 10-adic integer (987654321/(1-10^9))^(1/7).
 * @author Gregory Morse
 */
public class A309819 extends LambdaSequence {

  /** Construct the sequence. */
  public A309819() {
    super(0, HenselRoot.power(10, 1, Z.valueOf(1), 7, Z.valueOf(-109739369), Z.valueOf(111111111)).digits(0));
  }
}
