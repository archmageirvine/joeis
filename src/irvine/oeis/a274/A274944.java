package irvine.oeis.a274;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

import java.util.TreeSet;

/**
 * A274944 Numbers with at least three digits and with the property that the sum of the squares of the first and last digits equals the number obtained when the first and last digits are deleted.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A274944 extends FiniteSequence {

  private static TreeSet<Z> terms() {
    final TreeSet<Z> terms = new TreeSet<>();
    for (int a = 1; a < 10; ++a) {
      for (int b = 0; b < 10; ++b) {
        final int middle = a * a + b * b;
        terms.add(new Z(String.valueOf(a) + middle + b));
      }
    }
    return terms;
  }

  /** Construct the sequence. */
  public A274944() {
    super(1, FINITE, terms());
  }
}
