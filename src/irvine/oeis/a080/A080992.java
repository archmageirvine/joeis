package irvine.oeis.a080;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A080992 Entries in D\u00fcrer's magic square.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A080992 extends FiniteSequence {

  /** Construct the sequence. */
  public A080992() {
    super(1, FINITE, new Z[0]);
    // Complement the diagonals and exchange the two middle columns.
    for (int row = 0; row < 4; ++row) {
      for (int col = 0; col < 4; ++col) {
        final int k = col == 1 || col == 2 ? 3 - col : col;
        final int t = 4 * row + k + 1;
        add(Z.valueOf(k == row || k + row == 3 ? 17 - t : t));
      }
    }
  }
}
