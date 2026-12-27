package irvine.oeis.a216;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A216870 A maximal length five arithmetic progression of squares in a quadratic number field.
 * @author Georg Fischer, Gregory Morse
 */
public class A216870 extends FiniteSequence {

  /** Construct the sequence. */
  public A216870() {
    super(1, FINITE, new Z[0]);
    // The progression containing 7^2, 13^2 and 17^2 in Q(sqrt(409)).
    for (int k = 0; k < 5; ++k) {
      add(Z.valueOf(7 * 7 + k * (13 * 13 - 7 * 7)));
    }
  }
}
