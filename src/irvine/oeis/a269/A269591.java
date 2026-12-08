package irvine.oeis.a269;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A269591 Digits of one of the two 5-adic integers sqrt(-4).
 * @author Gregory Morse
 */
public class A269591 extends LambdaSequence {

  /** Construct the sequence. */
  public A269591() {
    super(0, HenselRoot.power(5, 1, Z.valueOf(1), 2, Z.valueOf(-4), Z.valueOf(1)).digits(0));
  }
}
