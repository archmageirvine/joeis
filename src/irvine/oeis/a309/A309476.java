package irvine.oeis.a309;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A309476 One of the two successive approximations up to 3^n for the 3-adic integer sqrt(-1/2).
 * @author Gregory Morse
 */
public class A309476 extends LambdaSequence {

  /** Construct the sequence. */
  public A309476() {
    super(0, HenselRoot.power(3, 1, Z.valueOf(1), 2, Z.valueOf(-1), Z.valueOf(2)).approximants());
  }
}
