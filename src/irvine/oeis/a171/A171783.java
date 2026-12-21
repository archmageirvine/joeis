package irvine.oeis.a171;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A171783 Third smallest divisor of smallest number having exactly n divisors.
 * @author Gregory Morse
 */
public class A171783 extends LambdaSequence {

  /** Construct the sequence. */
  public A171783() {
    super(3, n -> (Z.valueOf(n).isProbablePrime() ? Z.ONE : Z.ZERO).add(3));
  }
}
