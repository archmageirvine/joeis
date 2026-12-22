package irvine.oeis.a219;

import irvine.math.z.Z;
import irvine.oeis.base.DigitPairWalk;

/**
 * A219249 Lexicographically earliest sequence of positive integers such that the absolute difference of any two adjacent digits is prime.
 * @author Gregory Morse
 */
public class A219249 extends DigitPairWalk {

  /** Construct the sequence. */
  public A219249() {
    super(1, 1, (a, b) -> Z.valueOf(Math.abs(a - b)).isProbablePrime(), d -> true);
  }
}
