package irvine.oeis.a211;

import irvine.oeis.LambdaSequence;
import irvine.oeis.SymmetricZeroSumGrid;

/**
 * A211818 Number of (n+1)X(n+1) -10..10 symmetric matrices with every 2X2 subblock having sum zero and three or four distinct values.
 * four distinct values.
 * @author Gregory Morse
 */
public class A211818 extends LambdaSequence {

  /** Construct the sequence. */
  public A211818() {
    super(1, new SymmetricZeroSumGrid(10, 3, 4)::square);
  }
}
