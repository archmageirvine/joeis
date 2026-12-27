package irvine.oeis.a209;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

import java.text.Normalizer;
import java.time.Month;
import java.time.format.TextStyle;
import java.util.Locale;

/**
 * A209926 Concatenation of the months' names, spelled in French, with 'a'=1, ..., 'z'=26 (ignoring accents).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A209926 extends FiniteSequence {

  /** Construct the sequence. */
  public A209926() {
    super(1, FINITE, new Z[0]);
    for (final Month month : Month.values()) {
      final String name = Normalizer.normalize(month.getDisplayName(TextStyle.FULL, Locale.FRENCH), Normalizer.Form.NFD);
      for (int k = 0; k < name.length(); ++k) {
        final char c = name.charAt(k);
        if (c >= 'a' && c <= 'z') {
          add(Z.valueOf(c - 'a' + 1));
        }
      }
    }
  }
}
