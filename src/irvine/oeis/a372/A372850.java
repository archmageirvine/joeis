package irvine.oeis.a372;

import irvine.math.z.Z;
import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A372850 Numbers whose distinct prime indices are the binary indices of some prime number.
 * @author Gregory Morse
 */
public class A372850 extends PrimeIndexPredicateSequence {

  static Z bits(final int[] p) {
    Z mask = Z.ZERO;
    for (final int v : p) {
      mask = mask.setBit(v - 1);
    }
    return mask;
  }

  /** Construct the sequence. */
  public A372850() {
    super(false, p -> bits(p).isPrime());
  }
}
