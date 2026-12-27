package irvine.oeis.a239;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A239048 1 plus the n-th divisor of 24.
 * @author Georg Fischer, Gregory Morse
 */
public class A239048 extends FiniteSequence {

  /** Construct the sequence. */
  public A239048() {
    super(1, FINITE, new Z[0]);
    for (final Z d : Jaguar.factor(24).divisorsSorted()) {
      add(d.add(1));
    }
  }
}
