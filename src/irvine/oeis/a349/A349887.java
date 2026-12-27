package irvine.oeis.a349;

import irvine.oeis.FilterNumberSequence;
import irvine.util.string.English;

/**
 * A349887 Numbers which, when written in English, contain exactly one instance of the letter E.
 * @author Gregory Morse
 */
public class A349887 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A349887() {
    super(1, 0, n -> English.SINGLETON.toText(Math.toIntExact(n)).chars().filter(c -> c == 'e').count() == 1);
  }
}
