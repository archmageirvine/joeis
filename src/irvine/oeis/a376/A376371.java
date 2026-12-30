package irvine.oeis.a376;

import irvine.oeis.FilterPositionSequence;

/**
 * A376371 Numbers that occur exactly once in A036038, i.e., numbers m such that the multinomial coefficient (x_1 + ... + x_k)!/(x_1! * ... * x_k!), with 1 &lt;= x_1 &lt;= ... &lt;= x_k, is equal to m only when (x_1, ..., x_k) = (1, m-1).
 * @author Gregory Morse
 */
public class A376371 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A376371() {
    super(1, 2, new A376369(), 1);
  }
}
