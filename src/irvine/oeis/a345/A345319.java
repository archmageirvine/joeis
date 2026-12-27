package irvine.oeis.a345;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A345319 Numbers whose reciprocals have period 10.
 * @author Georg Fischer, Gregory Morse
 */
public class A345319 extends FiniteSequence {

  /** Construct the sequence. */
  public A345319() {
    super(1, FINITE, new Z[0]);
    // The order must divide 10 but neither 2 nor 5.
    for (final Z d : Jaguar.factor(Z.TEN.pow(10).subtract(1)).divisorsSorted()) {
      if (99 % d.longValue() != 0 && 99999 % d.longValue() != 0) {
        add(d);
      }
    }
  }
}
