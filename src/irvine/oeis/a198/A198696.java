package irvine.oeis.a198;

import irvine.math.z.Z;
import irvine.oeis.a196.A196175;

/**
 * A198696 Positions of local maxima in differences of primes, A001223.
 * @author Gregory Morse
 */
public class A198696 extends A196175 {

  @Override
  protected boolean accept(final Z left, final Z middle, final Z right) {
    return left.compareTo(middle) < 0 && right.compareTo(middle) < 0;
  }
}
