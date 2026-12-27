package irvine.oeis.a263;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a129.A129912;

/**
 * A263573 Intersection of A024365 and A129912.
 * @author Gregory Morse
 */
public class A263573 extends FilterSequence {

  /** Construct the sequence. */
  public A263573() {
    super(1, new A129912(), A263573::isPrimitiveArea);
  }

  private static boolean isPrimitiveArea(final Z area) {
    final Z twice = area.multiply2();
    for (final Z a : Jaguar.factor(twice).divisors()) {
      final Z b = twice.divide(a);
      if (a.compareTo(b) < 0 && a.gcd(b).isOne() && a.square().add(b.square()).isSquare()) {
        return true;
      }
    }
    return false;
  }
}
