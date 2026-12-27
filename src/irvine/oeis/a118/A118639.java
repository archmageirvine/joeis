package irvine.oeis.a118;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A118639 Smallest number expressible using the next Roman-numeral symbol under the vinculum system.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A118639 extends FiniteSequence {

  /** Construct the sequence. */
  public A118639() {
    super(1, FINITE, Z.ONE);
    // IV and IX, then their analogues up to a single vinculum.
    for (int place = 1; place <= 100000; place *= 10) {
      add(Z.valueOf(4L * place));
      add(Z.valueOf(9L * place));
    }
  }
}
