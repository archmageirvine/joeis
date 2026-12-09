package irvine.oeis.a237;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A237173 Number of (n+1)X(5+1) 0..3 arrays with the maximum minus the lower median of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A237173 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A237173() {
    super(6, 4, 0, -1, 0, 1);
  }
}
