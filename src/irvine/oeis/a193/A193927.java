package irvine.oeis.a193;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a062.A062039;

/**
 * A193927 Numbers m such that A062039(m+1) &lt; A062039(m).
 * @author Gregory Morse
 */
public class A193927 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A193927() {
    super(1, 0, new DifferenceSequence(0, new A062039()), NEGATIVE);
  }
}
