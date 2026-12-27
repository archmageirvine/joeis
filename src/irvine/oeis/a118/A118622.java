package irvine.oeis.a118;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.util.string.English;

/**
 * A118622 Numbers whose English names are 5 letters long.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A118622 extends FiniteSequence {

  /** Construct the sequence. */
  public A118622() {
    super(1, FINITE, new Z[0]);
    for (int n = 0; n < 100; ++n) {
      if (English.SINGLETON.toRawText(n).length() == 5) {
        add(Z.valueOf(n));
      }
    }
  }
}
