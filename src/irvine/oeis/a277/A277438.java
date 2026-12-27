package irvine.oeis.a277;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.util.string.French;

/**
 * A277438 Numbers whose letters are in alphabetical order when spelled in French.
 * @author Georg Fischer, Gregory Morse
 */
public class A277438 extends FiniteSequence {

  /** Construct the sequence. */
  public A277438() {
    super(1, FINITE, new Z[0]);
    // Larger names include mille, million, etc., with m before i.
    for (int n = 1; n < 1000; ++n) {
      final String s = French.SINGLETON.toText(n).replace("-", "").replace(" ", "");
      final char[] chars = s.toCharArray();
      Arrays.sort(chars);
      if (s.equals(new String(chars))) {
        add(Z.valueOf(n));
      }
    }
  }
}
