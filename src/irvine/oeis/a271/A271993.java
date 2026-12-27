package irvine.oeis.a271;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A271993 Main diagonal of the p-block in the periodic table of elements.
 * @author Georg Fischer, Gregory Morse
 */
public class A271993 extends FiniteSequence {

  /** Construct the sequence. */
  public A271993() {
    super(2, FINITE, new Z[0]);
    int end = 2;
    for (int n = 2; n <= 7; ++n) {
      final int shell = n / 2 + 1;
      end += 2 * shell * shell;
      add(Z.valueOf(end - (7 - n)));
    }
  }
}
