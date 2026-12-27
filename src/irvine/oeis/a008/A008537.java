package irvine.oeis.a008;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.util.string.English;

/**
 * A008537 Numbers that do not contain the letter 'n'.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A008537 extends FiniteSequence {

  /** Construct the sequence. */
  public A008537() {
    super(1, FINITE, new Z[0]);
    // "hundred", "thousand", "million", etc. all contain n.
    for (int k = 0; k < 100; ++k) {
      if (!English.SINGLETON.toText(k).contains("n")) {
        add(Z.valueOf(k));
      }
    }
  }
}
