package irvine.oeis.a219;

import irvine.math.z.Z;
import irvine.oeis.base.DigitPairWalk;

/**
 * A219250 Lexicographically earliest sequence of nonnegative integers such that the absolute difference of any two adjacent digits is prime.
 * @author Gregory Morse
 */
public class A219250 extends DigitPairWalk {

  /** Construct the sequence. */
  public A219250() {
    super(1, 0, (a, b) -> Z.valueOf(Math.abs(a - b)).isProbablePrime(), d -> true);
  }
}
