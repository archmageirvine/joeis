package irvine.oeis.a119;

import irvine.oeis.a072.A072991;
import irvine.util.string.English;

/**
 * A119796 Zero through ten in alphabetical order of English reverse spelling.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A119796 extends A072991 {

  /** Construct the sequence. */
  public A119796() {
    super(1, 0, 10, n -> new StringBuilder(English.SINGLETON.toText(n)).reverse().toString());
  }
}
