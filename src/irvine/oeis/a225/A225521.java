package irvine.oeis.a225;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.util.string.English;

/**
 * A225521 Cumulative number of letters in first n English names of playing card denominations: ace, two, three, ... jack, queen, king.
 * @author Georg Fischer, Gregory Morse
 */
public class A225521 extends FiniteSequence {

  /** Construct the sequence. */
  public A225521() {
    super(1, FINITE, new Z[0]);
    int letters = "ace".length();
    add(Z.valueOf(letters));
    for (int k = 2; k <= 10; ++k) {
      letters += English.SINGLETON.toText(k).length();
      add(Z.valueOf(letters));
    }
    for (final String face : new String[] {"jack", "queen", "king"}) {
      letters += face.length();
      add(Z.valueOf(letters));
    }
  }
}
