package irvine.oeis.a038;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a227.A227078;

/**
 * A038198 Numbers k such that k^2 + 7 is a power of 2.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A038198 extends FiniteSequence {

  /** Construct the sequence. */
  public A038198() {
    super(1, FINITE, new Z[0]);
    for (final Z k : new A227078().getInitTerms()) {
      add(k.sqrt());
    }
  }
}
