package irvine.oeis.a322;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.util.string.German;

/**
 * A322033 Numbers which when written in German do not contain the letter "e".
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A322033 extends FiniteSequence {

  /** Construct the sequence. */
  public A322033() {
    super(1, FINITE, new int[0]);
    // Larger names contain hundert, tausend, or a scale with an e.
    for (int k = 0; k < 100; ++k) {
      if (German.SINGLETON.toText(k).indexOf('e') < 0) {
        add(Z.valueOf(k));
      }
    }
  }
}
