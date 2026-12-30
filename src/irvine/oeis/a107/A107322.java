package irvine.oeis.a107;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;
import irvine.util.string.English;

/**
 * A107322 English name for number and its reverse have the same number of letters.
 * @author Gregory Morse
 */
public class A107322 extends FilterSequence {

  /** Construct the sequence. */
  public A107322() {
    super(0, new A001477(), k -> English.SINGLETON.toRawText(k.intValueExact()).length() == English.SINGLETON.toRawText(Functions.REVERSE.i(k)).length());
  }
}
