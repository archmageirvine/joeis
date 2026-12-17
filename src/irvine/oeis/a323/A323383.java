package irvine.oeis.a323;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A323383 Aliquot divisors of 24.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A323383 extends FiniteSequence {

  /** Construct the sequence. */
  public A323383() {
    super(1, FINITE, new Z[0]);
    for (final Z d : Jaguar.factor(24).divisorsSorted()) {
      if (d.longValue() < 24) {
        add(d);
      }
    }
  }
}
