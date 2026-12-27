package irvine.oeis.a094;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a092.A092697;

/**
 * A094676 a(n) = least number m such that the quotient m/n is obtained merely by shifting the leftmost digit of m to the right end and the second digit of m is not zero.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A094676 extends FiniteSequence {

  /** Construct the sequence. */
  public A094676() {
    super(1, FINITE, new Z[0]);
    final A092697 seq = new A092697();
    int n = 0;
    Z t;
    while ((t = seq.next()) != null) {
      add(t.multiply(++n));
    }
  }
}
