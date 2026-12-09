package irvine.oeis.a211;

import irvine.oeis.LambdaSequence;
import irvine.oeis.SymmetricZeroSumGrid;

/**
 * A211717 Number of (n+1)X(n+1) -11..11 symmetric matrices with every 2X2 subblock having sum zero and one, three or four distinct values.
 * or four distinct values.
 * @author Gregory Morse
 */
public class A211717 extends LambdaSequence {

  /** Construct the sequence. */
  public A211717() {
    super(1, new SymmetricZeroSumGrid(11, 1, 3, 4)::square);
  }
}
