package irvine.oeis.a096;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A096400 Number of equivalence classes of triangles having equal angles of integral degrees and smallest angle = n.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A096400 extends FiniteSequence {

  /** Construct the sequence. */
  public A096400() {
    super(1, FINITE, new Z[0]);
    // n <= b <= c, with b + c = 180 - n.
    for (int n = 1; n <= 60; ++n) {
      add(Z.valueOf((180 - n) / 2 - n + 1));
    }
  }
}
