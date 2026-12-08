package irvine.oeis.a321;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A321074 Digits of one of the two 11-adic integers sqrt(3).
 * @author Gregory Morse
 */
public class A321074 extends LambdaSequence {

  /** Construct the sequence. */
  public A321074() {
    super(0, HenselRoot.power(11, 1, Z.valueOf(5), 2, Z.valueOf(3), Z.valueOf(1)).digits(0));
  }
}
