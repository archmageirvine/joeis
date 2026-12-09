package irvine.oeis.a237;

import irvine.oeis.EqualRankedBlockSequence;

/**
 * A237174 Number of (n+1)X(6+1) 0..3 arrays with the maximum minus the lower median of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A237174 extends EqualRankedBlockSequence {

  /** Construct the sequence. */
  public A237174() {
    super(7, 4, 0, -1, 0, 1);
  }
}
