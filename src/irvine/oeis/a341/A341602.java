package irvine.oeis.a341;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A341602 Expansion of the 2-adic integer sqrt(-3/5) that ends in 01.
 * @author Gregory Morse
 */
public class A341602 extends LambdaSequence {

  /** Construct the sequence. */
  public A341602() {
    super(0, HenselRoot.power(2, 2, Z.valueOf(1), 2, Z.valueOf(-3), Z.valueOf(5)).digits(0));
  }
}
