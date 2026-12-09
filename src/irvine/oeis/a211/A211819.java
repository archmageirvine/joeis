package irvine.oeis.a211;

import irvine.oeis.LambdaSequence;
import irvine.oeis.SymmetricZeroSumGrid;

/**
 * A211819 Number of (n+1)X(n+1) -10..10 symmetric matrices with every 2X2 subblock having sum zero and one, three or four distinct values.
 * or four distinct values.
 * @author Gregory Morse
 */
public class A211819 extends LambdaSequence {

  /** Construct the sequence. */
  public A211819() {
    super(1, new SymmetricZeroSumGrid(10, 1, 3, 4)::square);
  }
}
