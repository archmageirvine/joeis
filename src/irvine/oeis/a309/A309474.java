package irvine.oeis.a309;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A309474 Digits of one of the two 3-adic integers sqrt(-1/2).
 * @author Gregory Morse
 */
public class A309474 extends LambdaSequence {

  /** Construct the sequence. */
  public A309474() {
    super(0, HenselRoot.power(3, 1, Z.valueOf(1), 2, Z.valueOf(-1), Z.valueOf(2)).digits(0));
  }
}
