package irvine.oeis.a119;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;
import irvine.util.string.English;

/**
 * A119482 Numbers that are diminished by taking its sum of letters (writing out its English name and adding the letters using a=1, b=2, c=3, ...).
 * @author Gregory Morse
 */
public class A119482 extends FilterSequence {

  /** Construct the sequence. */
  public A119482() {
    super(1, new A001477(), k -> k.compareTo(English.SINGLETON.toRawText(k.intValueExact()).chars().map(c -> c - 'a' + 1).sum()) > 0);
  }
}
