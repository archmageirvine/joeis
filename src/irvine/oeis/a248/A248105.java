package irvine.oeis.a248;

import irvine.math.function.Functions;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a010.A010060;

/**
 * A248105 Positions of 1,0,1 in the Thue-Morse sequence (A010060).
 * @author Gregory Morse
 */
public class A248105 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A248105() {
    super(1, 1, new A010060(), (n, k) -> k.intValue() == 1
      && Functions.THUE_MORSE.i(n) != 1 && Functions.THUE_MORSE.i(n + 1L) == 1);
  }
}
