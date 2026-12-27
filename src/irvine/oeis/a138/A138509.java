package irvine.oeis.a138;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a137.A137583;

/**
 * A138509 Janet (or left-step) periodic table from right to left. 120 terms. 8 rows, 32 columns without spaces.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A138509 extends FiniteSequence {

  /** Construct the sequence. */
  public A138509() {
    super(1, FINITE, new Z[0]);
    final A137583 lengths = new A137583();
    int z = 0;
    Z t;
    while ((t = lengths.next()) != null) {
      for (int k = t.intValue(); k > 0; --k) {
        add(Z.valueOf(z + k));
      }
      z += t.intValue();
    }
  }
}
