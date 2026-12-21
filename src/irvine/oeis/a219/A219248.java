package irvine.oeis.a219;

import irvine.math.z.Z;
import irvine.oeis.base.DigitPairWalk;

/**
 * A219248 Numbers such that the absolute difference of any two adjacent (decimal) digits is prime.
 * @author Gregory Morse
 */
public class A219248 extends DigitPairWalk {

  /** Construct the sequence. */
  public A219248() {
    super(1, true, (a, b) -> Z.valueOf(Math.abs(a - b)).isProbablePrime());
  }
}
