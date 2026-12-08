package irvine.oeis.a321;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A321108 Digits of one of the three 13-adic integers 5^(1/3) that is related to A321105.
 * @author Gregory Morse
 */
public class A321108 extends LambdaSequence {

  /** Construct the sequence. */
  public A321108() {
    super(0, HenselRoot.power(13, 1, Z.valueOf(11), 3, Z.valueOf(5), Z.valueOf(1)).digits(0));
  }
}
