package irvine.oeis.a151;

import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002808;
import irvine.oeis.recur.FixedWindowSums;

/**
 * A151741 Composite which are the sum of three consecutive composite numbers.
 * @author Gregory Morse
 */
public class A151741 extends FilterSequence {

  /** Construct the sequence. */
  public A151741() {
    super(1, new FixedWindowSums(new A002808(), 3), k -> !k.isProbablePrime());
  }
}
