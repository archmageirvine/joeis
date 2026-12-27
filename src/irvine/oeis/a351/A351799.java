package irvine.oeis.a351;

import irvine.oeis.FilterNumberSequence;
import irvine.util.string.French;

/**
 * A351799 Numbers which, when written in French, contain exactly one instance of the letter E.
 * @author Gregory Morse
 */
public class A351799 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A351799() {
    super(1, 0, n -> French.SINGLETON.toText(Math.toIntExact(n)).replace('\u00E9', 'e').chars().filter(c -> c == 'e').count() == 1);
  }
}
