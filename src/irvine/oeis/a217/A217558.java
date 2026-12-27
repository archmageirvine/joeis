package irvine.oeis.a217;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A217558 Split-and-swap on 8-bit integers.
 * @author Georg Fischer, Gregory Morse
 */
public class A217558 extends FiniteSequence {

  /** Construct the sequence. */
  public A217558() {
    super(0, FINITE, new Z[0]);
    for (int k = 0; k < 256; ++k) {
      add(Z.valueOf(((k & 15) << 4) | (k >>> 4)));
    }
  }
}
