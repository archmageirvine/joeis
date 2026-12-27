package irvine.oeis.a352;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A352422 Number of points available in a frame of snooker when there are n object balls remaining on the table.
 * @author Georg Fischer, Gregory Morse
 */
public class A352422 extends FiniteSequence {

  /** Construct the sequence. */
  public A352422() {
    super(0, FINITE, new Z[0]);
    int points = 0;
    add(Z.ZERO);
    for (int n = 1; n <= 21; ++n) {
      points += n <= 6 ? 8 - n : 8;
      add(Z.valueOf(points));
    }
  }
}
