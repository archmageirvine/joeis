package irvine.oeis.a211;

import irvine.oeis.LambdaSequence;
import irvine.oeis.SymmetricZeroSumGrid;

/**
 * A211446 Number of (n+1) X (n+1) -7..7 symmetric matrices with every 2 X 2 subblock having sum zero and three or four distinct values.
 * four distinct values.
 * @author Gregory Morse
 */
public class A211446 extends LambdaSequence {

  /** Construct the sequence. */
  public A211446() {
    super(1, new SymmetricZeroSumGrid(7, 3, 4)::square);
  }
}
