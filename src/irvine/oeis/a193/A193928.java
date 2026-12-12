package irvine.oeis.a193;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a062.A062039;

/**
 * A193928 Numbers m such that A062039(m) &lt;= A062039(m+1).
 * @author Gregory Morse
 */
public class A193928 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A193928() {
    super(1, 0, new DifferenceSequence(0, new A062039()), k -> k.signum() >= 0);
  }
}
