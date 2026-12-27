package irvine.oeis.a104;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.util.string.French;

/**
 * A104122 Numbers that are written (in French) with only one of the letters a,e,i,o,u,y.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A104122 extends FiniteSequence {

  /** Construct the sequence. */
  public A104122() {
    super(1, FINITE, new Z[0]);
    // Every higher name includes "mille" or a higher scale.
    for (int n = 1; n < 1000; ++n) {
      if (French.SINGLETON.toRawText(n).chars().filter(c -> "aeiouy".indexOf(c) >= 0).count() == 1) {
        add(Z.valueOf(n));
      }
    }
  }
}
