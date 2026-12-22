package irvine.oeis.a362;

import irvine.math.z.Z;
import irvine.oeis.base.DigitPairWalk;

/**
 * A362417 Beginning with 1, smallest positive integer not yet in the sequence such that two adjacent digits A and B of the sequence (also ignoring commas between terms) produce a prime = A + 2B. This is the earliest infinitely extensible such sequence.
 * @author Gregory Morse
 */
public class A362417 extends DigitPairWalk {

  /** Construct the sequence. */
  public A362417() {
    super(1, 1, (a, b) -> Z.valueOf(a + 2 * b).isProbablePrime(),
            d -> d != 2 && d != 4 && d != 6 && d != 8);
  }
}
