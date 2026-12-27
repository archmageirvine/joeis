package irvine.oeis.a138;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a137.A137325;

/**
 * A138096 Number of elements in the n-th column of the second extension of the Mendeleyev-Seaborg periodic table of elements.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A138096 extends FiniteSequence {

  /** Construct the sequence. */
  public A138096() {
    super(1, FINITE, new Z[0]);
    // Move the two s columns to the front, and helium to the last column.
    final A137325 janet = new A137325();
    add(Z.SEVEN);
    add(Z.SIX);
    for (int k = 0; k < 29; ++k) {
      add(janet.next());
    }
    add(janet.next().add(1));
  }
}
