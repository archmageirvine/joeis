package irvine.oeis.a151;

import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002808;
import irvine.oeis.recur.FixedWindowSums;

/**
 * A151742 Composite numbers which are the sum of four consecutive composite numbers.
 * @author Gregory Morse
 */
public class A151742 extends FilterSequence {

  /** Construct the sequence. */
  public A151742() {
    super(1, new FixedWindowSums(new A002808(), 4), k -> !k.isProbablePrime());
  }
}
