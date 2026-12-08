package irvine.oeis.a322;

import irvine.math.padic.HenselRoot;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A322217 Expansion of the 2-adic integer sqrt(17) that ends in 01.
 * @author Gregory Morse
 */
public class A322217 extends LambdaSequence {

  /** Construct the sequence. */
  public A322217() {
    super(0, HenselRoot.power(2, 2, Z.valueOf(1), 2, Z.valueOf(17), Z.valueOf(1)).digits(0));
  }
}
