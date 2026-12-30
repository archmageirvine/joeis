package irvine.oeis.a368;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;
import irvine.util.string.English;

/**
 * A368828 Numbers with the same number of zeros and letters O in their English name.
 * @author Gregory Morse
 */
public class A368828 extends FilterSequence {

  /** Construct the sequence. */
  public A368828() {
    super(1, new A001477(), k -> k.toString().chars().filter(c -> c == '0').count() == English.SINGLETON.toRawText(k.intValueExact()).chars().filter(c -> c == 'o').count());
  }
}
