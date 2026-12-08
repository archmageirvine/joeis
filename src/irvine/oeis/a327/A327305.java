package irvine.oeis.a327;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A327305 Digits of one of the two 5-adic integers sqrt(-9) that is related to A327303.
 * @author Gregory Morse
 */
public class A327305 extends LambdaSequence {

  /** Construct the sequence. */
  public A327305() {
    super(0, HenselRoot.power(5, 1, Z.valueOf(4), 2, Z.valueOf(-9), Z.valueOf(1)).digits(0));
  }
}
