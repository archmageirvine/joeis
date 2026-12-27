package irvine.oeis.a162;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a018.A018226;

/**
 * A162523 First differences of magic numbers A018226, divided by 2.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A162523 extends FiniteSequence {

  /** Construct the sequence. */
  public A162523() {
    super(1, FINITE, new Z[0]);
    final A018226 seq = new A018226();
    Z prev = seq.next();
    Z t;
    while ((t = seq.next()) != null) {
      add(t.subtract(prev).divide2());
      prev = t;
    }
  }
}
