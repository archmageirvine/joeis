package irvine.oeis.a135;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A135636 Values of x in positive solutions (x,y,z) to the Diophantine 43x+7y+17z=400.
 * @author Georg Fischer, Gregory Morse
 */
public class A135636 extends FiniteSequence {

  protected A135636(final int coordinate) {
    super(1, FINITE, new Z[0]);
    for (int x = 1; 43 * x < 400; ++x) {
      for (int y = 1; 43 * x + 7 * y < 400; ++y) {
        final int r = 400 - 43 * x - 7 * y;
        if (r % 17 == 0) {
          add(Z.valueOf(coordinate == 0 ? x : coordinate == 1 ? y : r / 17));
        }
      }
    }
  }

  /** Construct the sequence. */
  public A135636() {
    this(0);
  }
}
