package irvine.oeis.a064;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A064265 Paschal regular in Julian calendar for a year with Golden Number n.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A064265 extends FiniteSequence {

  /** Construct the sequence. */
  public A064265() {
    super(1, FINITE, new Z[0]);
    for (final Z clavis : new A064267().getInitTerms()) {
      add(Z.valueOf(clavis.mod(7)));
    }
  }
}
