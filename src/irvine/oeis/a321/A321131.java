package irvine.oeis.a321;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A321131 Values of m (mod 25), where A317905(m) = 1. Values of m (mod 25) such that V(m) = 1, where V(m) indicates the constant convergence speed of the tetration base m.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A321131 extends FiniteSequence {

  /** Construct the sequence. */
  public A321131() {
    super(2, FINITE, new int[0]);
    // For 5 not dividing m, the unit-speed case of A317905 is v_5(m^4 - 1) = 1.
    for (int m = 1; m < 25; ++m) {
      if (m % 5 != 0 && m * m * m * m % 25 != 1) {
        add(Z.valueOf(m));
      }
    }
  }
}
