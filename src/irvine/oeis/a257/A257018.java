package irvine.oeis.a257;

import irvine.oeis.InterleaveSequence;
import irvine.oeis.a002.A002620;

/**
 * A257018 Rectangular array read by columns: row i shows the numbers whose greedy quarter-squares representation consists of i terms, for i = 1, 2, 3, 4.
 * @author Gregory Morse
 */
public class A257018 extends InterleaveSequence {

  /** Construct the sequence. */
  public A257018() {
    super(1, new A002620().skip(1), new A257019(), new A257020(), new A257021());
  }
}
