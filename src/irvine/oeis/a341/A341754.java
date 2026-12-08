package irvine.oeis.a341;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A341754 Expansion of the 2-adic integer 17^(1/4) that ends in 11.
 * @author Gregory Morse
 */
public class A341754 extends LambdaSequence {

  /** Construct the sequence. */
  public A341754() {
    super(0, HenselRoot.power(2, 3, Z.valueOf(3), 4, Z.valueOf(17), Z.valueOf(1)).digits(0));
  }
}
