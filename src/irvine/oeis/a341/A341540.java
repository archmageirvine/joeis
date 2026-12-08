package irvine.oeis.a341;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A341540 Expansion of the 2-adic integer sqrt(17) that ends in 11.
 * @author Gregory Morse
 */
public class A341540 extends LambdaSequence {

  /** Construct the sequence. */
  public A341540() {
    super(0, HenselRoot.power(2, 2, Z.valueOf(3), 2, Z.valueOf(17), Z.valueOf(1)).digits(0));
  }
}
