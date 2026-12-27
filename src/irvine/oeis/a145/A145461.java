package irvine.oeis.a145;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a010.A010785;

/**
 * A145461 Numbers that can be written with a single digit in base 10 as well as in some base b&lt;10.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A145461 extends FiniteSequence {

  /** Construct the sequence. */
  public A145461() {
    super(1, FINITE, new Z[0]);
    final A010785 repdigits = new A010785();
    while (size() < 11) {
      final Z n = repdigits.next();
      for (int base = 2; base < 10; ++base) {
        if (n.toString(base).chars().distinct().count() == 1) {
          add(n);
          break;
        }
      }
    }
  }
}
