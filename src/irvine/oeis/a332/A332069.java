package irvine.oeis.a332;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;
import irvine.util.string.English;

/**
 * A332069 Numbers whose American English name contains all 5 vowels in alphabetical order.
 * @author Gregory Morse
 */
public class A332069 extends FilterSequence {

  /** Construct the sequence. */
  public A332069() {
    super(1, new A001477(), k -> English.SINGLETON.toRawText(k.intValueExact()).matches(".*a.*e.*i.*o.*u.*"));
  }
}
