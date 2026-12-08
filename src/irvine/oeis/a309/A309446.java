package irvine.oeis.a309;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A309446 Coefficients in 7-adic expansion of 3^(1/5).
 * @author Gregory Morse
 */
public class A309446 extends LambdaSequence {

  /** Construct the sequence. */
  public A309446() {
    super(0, HenselRoot.power(7, 1, Z.valueOf(5), 5, Z.valueOf(3), Z.valueOf(1)).digits(0));
  }
}
