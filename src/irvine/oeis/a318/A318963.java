package irvine.oeis.a318;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A318963 Digits of one of the two 2-adic integers sqrt(-7) that ends in 11.
 * @author Gregory Morse
 */
public class A318963 extends LambdaSequence {

  /** Construct the sequence. */
  public A318963() {
    super(0, HenselRoot.power(2, 2, Z.valueOf(3), 2, Z.valueOf(-7), Z.valueOf(1)).digits(0));
  }
}
