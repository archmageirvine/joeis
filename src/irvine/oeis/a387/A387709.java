package irvine.oeis.a387;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a386.A386427;

/**
 * A387709
 * @author Gregory Morse
 */
public class A387709 extends FilterSequence {

  private static boolean primitive(final Z n) {
    // Abundancy is monotone under divisibility, so maximal divisors suffice.
    for (final Z p : Jaguar.factor(n).toZArray()) {
      final Z d = n.divide(p);
      if (Functions.SIGMA1.z(d).compareTo(d.multiply2()) >= 0) {
        return false;
      }
    }
    return true;
  }

  /** Construct the sequence. */
  public A387709() {
    super(1, new A386427(), A387709::primitive);
  }
}
