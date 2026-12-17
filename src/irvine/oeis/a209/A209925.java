package irvine.oeis.a209;

import java.time.Month;
import java.time.format.TextStyle;
import java.util.Arrays;
import java.util.Locale;

import irvine.oeis.FiniteSequence;

/**
 * A209925 ASCII encoded concatenation of the months' names, spelled in English.
 * @author Georg Fischer
 */
public class A209925 extends FiniteSequence {

  /** Construct the sequence. */
  public A209925() {
    super(1, FINITE, Arrays.stream(Month.values()).flatMapToInt(m -> m.getDisplayName(TextStyle.FULL, Locale.ENGLISH).chars()).toArray());
  }
}
