package irvine.oeis.a239;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A239604 Width or height, given in millimeters, of ISO A paper formats.
 * @author Georg Fischer, Gregory Morse
 */
public class A239604 extends FiniteSequence {

  /** Construct the sequence. */
  public A239604() {
    super(1, FINITE, new Z[0]);
    final double ratio = Math.sqrt(Math.sqrt(2));
    final long width = Math.round(1000 / ratio);
    final long height = Math.round(1000 * ratio);
    // ISO A0 is a square meter, with subsequent cuts rounded down.
    for (int k = 5; k >= 0; --k) {
      add(Z.valueOf(width >> k));
      add(Z.valueOf(height >> k));
    }
    add(Z.valueOf(2 * width));
    add(Z.valueOf(2 * height));
  }
}
