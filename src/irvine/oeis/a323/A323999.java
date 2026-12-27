package irvine.oeis.a323;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A323999 Start with 348, then successively apply /12, -11, *10, /9, -8, *7, /6, -5, *4, /3, -2, *1.
 * @author Georg Fischer, Gregory Morse
 */
public class A323999 extends FiniteSequence {

  /** Construct the sequence. */
  public A323999() {
    super(1, FINITE, new Z[0]);
    Z t = Z.valueOf(348);
    add(t);
    for (int n = 12; n > 0; n -= 3) {
      t = t.divide(n);
      add(t);
      t = t.subtract(n - 1);
      add(t);
      t = t.multiply(n - 2);
      add(t);
    }
  }
}
