package irvine.oeis.a003;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A003556 Numbers that are both square and tetrahedral.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A003556 extends FiniteSequence {

  /** Construct the sequence. */
  public A003556() {
    super(1, FINITE, new Z[0]);
    // Meyl proved there are three positive solutions.
    for (int k = 0; size() < 4; ++k) {
      final Z t = Functions.TETRAHEDRAL.z(k);
      if (t.isSquare()) {
        add(t);
      }
    }
  }
}
