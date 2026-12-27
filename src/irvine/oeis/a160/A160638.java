package irvine.oeis.a160;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A160638 Bit-reversed 8-bit binary numbers.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A160638 extends FiniteSequence {

  /** Construct the sequence. */
  public A160638() {
    super(0, FINITE, new Z[0]);
    for (int n = 0; n < 256; ++n) {
      add(Z.valueOf(Integer.reverse(n) >>> 24));
    }
  }
}
