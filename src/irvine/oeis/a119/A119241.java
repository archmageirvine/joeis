package irvine.oeis.a119;

import irvine.oeis.a000.A000290;
import irvine.oeis.a001.A001694;
import irvine.oeis.transform.IntervalCountSequence;

/**
 * A119241 Number of powerful numbers (A001694) between consecutive squares n^2 and (n+1)^2.
 * @author Gregory Morse
 */
public class A119241 extends IntervalCountSequence {

  /** Construct the sequence. */
  public A119241() {
    super(1, new A000290().skip(1), new A001694(), false);
  }
}
