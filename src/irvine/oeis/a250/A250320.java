package irvine.oeis.a250;

import irvine.oeis.SignedWindowSum.Score;
import irvine.oeis.SignedWindowTable;

/**
 * A250320 T(n,k)=Number of length n+2 0..k arrays with the sum of second differences squared multiplied by some arrangement of +-1 equal to zero.
 * @author Gregory Morse
 */
public class A250320 extends SignedWindowTable {

  /** Construct the sequence. */
  public A250320() {
    super(Score.SECOND_SQUARE);
  }
}
