package irvine.oeis.a208;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A208090 100 written in base -n.
 * @author Georg Fischer, Gregory Morse
 */
public class A208090 extends FiniteSequence {

  /** Construct the sequence. */
  public A208090() {
    super(2, FINITE, new Z[0]);
    for (int b = 2; b <= 14; ++b) {
      int n = 100;
      long place = 1;
      long value = 0;
      while (n != 0) {
        final int r = Math.floorMod(n, b);
        value += place * r;
        place *= 10;
        n = (r - n) / b;
      }
      add(Z.valueOf(value));
    }
  }
}
