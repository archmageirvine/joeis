package irvine.oeis.a084;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A084912 a(1) = 1024; a(n) = 5*a(n-1)/8.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A084912 extends FiniteSequence {

  /** Construct the sequence. */
  public A084912() {
    super(1, FINITE, 1024);
    Z t = a(1);
    while (t.mod(8) == 0) {
      t = t.divide(8).multiply(5);
      add(t);
    }
  }
}
