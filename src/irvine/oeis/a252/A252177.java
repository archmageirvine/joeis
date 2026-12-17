package irvine.oeis.a252;

import irvine.oeis.SignedWindowSum.Score;
import irvine.oeis.SignedWindowTable;

/**
 * A252177 T(n,k)=Number of length n+2 0..k arrays with the sum of the maximum minus the minimum of adjacent triples multiplied by some arrangement of +-1 equal to zero.
 * @author Gregory Morse
 */
public class A252177 extends SignedWindowTable {

  /** Construct the sequence. */
  public A252177() {
    super(Score.RANGE);
  }
}
