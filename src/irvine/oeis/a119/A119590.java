package irvine.oeis.a119;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A119590 a(n) = position of n in the lexicographical ordering A119589 of natural numbers from 1 to 100.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A119590 extends FiniteSequence {

  /** Construct the sequence. */
  public A119590() {
    super(1, FINITE, new Z[0]);
    final A119589 order = new A119589();
    final Z[] inverse = new Z[order.size()];
    for (int k = 1; k <= inverse.length; ++k) {
      inverse[order.next().intValueExact() - 1] = Z.valueOf(k);
    }
    for (final Z n : inverse) {
      add(n);
    }
  }
}
