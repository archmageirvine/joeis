package irvine.oeis.a321;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A321079 Digits of one of the two 11-adic integers sqrt(5).
 * @author Gregory Morse
 */
public class A321079 extends LambdaSequence {

  /** Construct the sequence. */
  public A321079() {
    super(0, HenselRoot.power(11, 1, Z.valueOf(7), 2, Z.valueOf(5), Z.valueOf(1)).digits(0));
  }
}
