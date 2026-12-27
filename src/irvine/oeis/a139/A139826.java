package irvine.oeis.a139;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a000.A000926;

/**
 * A139826 Squarefree idoneal numbers (A000926).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A139826 extends FiniteSequence {

  /** Construct the sequence. */
  public A139826() {
    super(1, FINITE, new Z[0]);
    for (final Z n : new A000926().getInitTerms()) {
      if (Functions.MOBIUS.i(n) != 0) {
        add(n);
      }
    }
  }
}
