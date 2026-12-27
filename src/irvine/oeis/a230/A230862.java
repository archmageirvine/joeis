package irvine.oeis.a230;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.util.string.English;

/**
 * A230862 Start with 0; each term when spelled out must start with the last letter of the previous term and must be the smallest such number that is greater than the previous term.
 * @author Georg Fischer, Gregory Morse
 */
public class A230862 extends FiniteSequence {

  /** Construct the sequence. */
  public A230862() {
    super(0, FINITE, new Z[0]);
    add(Z.ZERO);
    char c = 'o';
    for (int n = 1; c != 'y'; ++n) {
      final String s = English.SINGLETON.toText(n);
      if (s.charAt(0) == c) {
        add(Z.valueOf(n));
        c = s.charAt(s.length() - 1);
      }
    }
  }
}
