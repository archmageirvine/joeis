package irvine.oeis.a240;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A240908 The sequency numbers of the 8 rows of a version of the Hadamard-Walsh matrix of order 8.
 * @author Georg Fischer, Gregory Morse
 */
public class A240908 extends FiniteSequence {

  A240908(final int order) {
    super(1, FINITE, new Z[0]);
    for (int row = 0; row < order; ++row) {
      int changes = 0;
      for (int col = 1; col < order; ++col) {
        changes += Integer.bitCount(row & (col ^ (col - 1))) & 1;
      }
      add(Z.valueOf(changes));
    }
  }

  /** Construct the sequence. */
  public A240908() {
    this(8);
  }
}
