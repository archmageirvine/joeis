package irvine.oeis.a211;

import irvine.oeis.LambdaSequence;
import irvine.oeis.SymmetricZeroSumGrid;

/**
 * A211472 Number of (n+1)X(n+1) -8..8 symmetric matrices with every 2X2 subblock having sum zero and one, three or four distinct values.
 * four distinct values.
 * @author Gregory Morse
 */
public class A211472 extends LambdaSequence {

  /** Construct the sequence. */
  public A211472() {
    super(1, new SymmetricZeroSumGrid(8, 1, 3, 4)::square);
  }
}
