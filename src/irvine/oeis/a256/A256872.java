package irvine.oeis.a256;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A256872 Numbers whose binary expansion is the concatenation of the binary expansion of two prime numbers in at least two ways.
 * @author Gregory Morse
 */
public class A256872 extends FilterSequence {

  private static boolean is(final Z n) {
    boolean found = false;
    for (int k = 1; k < n.bitLength(); ++k) {
      if (n.testBit(k - 1) && n.shiftRight(k).isProbablePrime() && n.mod(Z.ONE.shiftLeft(k)).isProbablePrime()) {
        if (found) {
          return true;
        }
        found = true;
      }
    }
    return false;
  }

  /** Construct the sequence. */
  public A256872() {
    super(1, new A000027(), A256872::is);
  }
}
