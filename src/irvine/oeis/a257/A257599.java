package irvine.oeis.a257;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a001.A001616;
import irvine.oeis.a091.A091401;

/**
 * A257599 Cusp numbers of terms of A091401.
 * @author Georg Fischer, Gregory Morse
 */
public class A257599 extends FiniteSequence {

  /** Construct the sequence. */
  public A257599() {
    super(1, FINITE, new Z[0]);
    final A091401 levels = new A091401();
    final A001616 cusps = new A001616();
    Z level = levels.next();
    for (int n = 1; level != null; ++n) {
      final Z count = cusps.next();
      if (level.intValue() == n) {
        add(count);
        level = levels.next();
      }
    }
  }
}
