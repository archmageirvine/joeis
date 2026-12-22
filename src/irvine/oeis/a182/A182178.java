package irvine.oeis.a182;

import irvine.math.z.Z;
import irvine.oeis.base.DigitPairWalk;

/**
 * A182178 Beginning with 1, smallest positive integer not yet in the sequence such that two adjacent digits of the sequence (also ignoring commas between terms) sum to a prime.
 * @author Gregory Morse
 */
public class A182178 extends DigitPairWalk {

  /** Construct the sequence. */
  public A182178() {
    super(1, 1, (a, b) -> Z.valueOf(a + b).isProbablePrime(), d -> true);
  }
}
