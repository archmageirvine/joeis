package irvine.oeis.a182;

import irvine.math.z.Z;
import irvine.oeis.base.DigitPairWalk;

/**
 * A182175 Numbers with the property that every pair of adjacent digits sum to a prime number.
 * @author Gregory Morse
 */
public class A182175 extends DigitPairWalk {

  /** Construct the sequence. */
  public A182175() {
    super(1, true, (a, b) -> Z.valueOf(a + b).isProbablePrime());
  }
}
