package irvine.oeis.a072;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.util.string.English;

/**
 * A072954 Numbers without letters a, i, l or t.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A072954 extends FiniteSequence {

  /**
   * Construct the sequence.
   * @param excluded forbidden letters
   */
  protected A072954(final String excluded) {
    super(1, FINITE, new Z[0]);
    // "thousand" contains a and every higher scale contains i.
    for (int n = 0; n < 1000; ++n) {
      if (English.SINGLETON.toRawText(n).chars().noneMatch(c -> excluded.indexOf(c) >= 0)) {
        add(Z.valueOf(n));
      }
    }
  }

  /** Construct the sequence. */
  public A072954() {
    this("ailt");
  }
}
