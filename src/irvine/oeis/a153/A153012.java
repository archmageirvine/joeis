package irvine.oeis.a153;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.a002.A002193;

/**
 * A153012 Differences between adjacent digits of square root of 2.
 * @author Gregory Morse
 */
public class A153012 extends DifferenceSequence {

  /** Construct the sequence. */
  public A153012() {
    super(1, new A002193());
  }
}
