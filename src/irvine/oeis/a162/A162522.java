package irvine.oeis.a162;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a018.A018226;

/**
 * A162522 First differences of magic numbers A018226.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A162522 extends FiniteSequence {

  /** Construct the sequence. */
  public A162522() {
    super(1, FINITE, new Z[0]);
    final A018226 seq = new A018226();
    Z prev = seq.next();
    Z t;
    while ((t = seq.next()) != null) {
      add(t.subtract(prev));
      prev = t;
    }
  }
}
