package irvine.oeis.a318;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A318962 Digits of one of the two 2-adic integers sqrt(-7) that ends in 01.
 * @author Gregory Morse
 */
public class A318962 extends LambdaSequence {

  /** Construct the sequence. */
  public A318962() {
    super(0, HenselRoot.power(2, 2, Z.valueOf(1), 2, Z.valueOf(-7), Z.valueOf(1)).digits(0));
  }
}
