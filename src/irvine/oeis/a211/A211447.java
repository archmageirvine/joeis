package irvine.oeis.a211;

import irvine.oeis.LambdaSequence;
import irvine.oeis.SymmetricZeroSumGrid;

/**
 * A211447 Number of (n+1)X(n+1) -7..7 symmetric matrices with every 2X2 subblock having sum zero and one, three or four distinct values.
 * four distinct values.
 * @author Gregory Morse
 */
public class A211447 extends LambdaSequence {

  /** Construct the sequence. */
  public A211447() {
    super(1, new SymmetricZeroSumGrid(7, 1, 3, 4)::square);
  }
}
