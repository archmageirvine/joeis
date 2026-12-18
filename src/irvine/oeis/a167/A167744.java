package irvine.oeis.a167;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a028.A028375;

/**
 * A167744 Squares that become a prime number when some single digit is inserted in front of its decimal expansion.
 * @author Georg Fischer
 */
public class A167744 extends FilterSequence {

  /** Construct the sequence. */
  public A167744() {
    super(1, new A028375(), A167744::is);
  }

  private static boolean is(final Z square) {
    final Z place = Z.TEN.pow(square.toString().length());
    for (int d = 1; d <= 9; ++d) {
      if (place.multiply(d).add(square).isProbablePrime()) {
        return true;
      }
    }
    return false;
  }
}
