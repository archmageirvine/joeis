package irvine.oeis.a250;

import irvine.oeis.SignedWindowSum.Score;
import irvine.oeis.SignedWindowTable;

/**
 * A250277 T(n,k)=Number of length n+1 0..k arrays with the sum of the squares of adjacent differences multiplied by some arrangement of +-1 equal to zero.
 * @author Gregory Morse
 */
public class A250277 extends SignedWindowTable {

  /** Construct the sequence. */
  public A250277() {
    super(Score.SQUARE);
  }
}
