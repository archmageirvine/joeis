package irvine.oeis.a269;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A269592 Digits of one of the two 5-adic integers sqrt(-4). Here the ones related to A269590.
 * @author Gregory Morse
 */
public class A269592 extends LambdaSequence {

  /** Construct the sequence. */
  public A269592() {
    super(0, HenselRoot.power(5, 1, Z.valueOf(4), 2, Z.valueOf(-4), Z.valueOf(1)).digits(0));
  }
}
