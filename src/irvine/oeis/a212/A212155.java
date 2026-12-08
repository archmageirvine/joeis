package irvine.oeis.a212;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A212155 Digits of one of the three 7-adic integers (-1)^(1/3).
 * @author Gregory Morse
 */
public class A212155 extends LambdaSequence {

  /** Construct the sequence. */
  public A212155() {
    super(0, HenselRoot.power(7, 1, Z.valueOf(5), 3, Z.valueOf(-1), Z.valueOf(1)).digits(0));
  }
}
