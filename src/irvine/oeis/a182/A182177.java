package irvine.oeis.a182;

import irvine.math.z.Z;
import irvine.oeis.base.DigitPairWalk;

/**
 * A182177 Beginning with 0, smallest positive integer not yet in the sequence such that two adjacent digits of the sequence (also ignoring commas between terms) sum to a prime.
 * @author Gregory Morse
 */
public class A182177 extends DigitPairWalk {

  /** Construct the sequence. */
  public A182177() {
    super(1, 0, (a, b) -> Z.valueOf(a + b).isProbablePrime(), d -> true);
  }
}
