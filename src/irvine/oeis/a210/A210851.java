package irvine.oeis.a210;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A210851 Digits of one of the two 5-adic integers sqrt(-1).
 * @author Gregory Morse
 */
public class A210851 extends LambdaSequence {

  /** Construct the sequence. */
  public A210851() {
    super(0, HenselRoot.power(5, 1, Z.valueOf(3), 2, Z.valueOf(-1), Z.valueOf(1)).digits(0));
  }
}
