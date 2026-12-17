package irvine.oeis.a250;

import irvine.oeis.SignedWindowSum.Score;
import irvine.oeis.SignedWindowTable;

/**
 * A250229 T(n,k)=Number of length n+1 0..k arrays with the sum of the cubes of adjacent differences multiplied by some arrangement of +-1 equal to zero.
 * @author Gregory Morse
 */
public class A250229 extends SignedWindowTable {

  /** Construct the sequence. */
  public A250229() {
    super(Score.CUBE);
  }
}
