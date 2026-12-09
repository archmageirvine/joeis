package irvine.oeis.a211;

import irvine.oeis.LambdaSequence;
import irvine.oeis.SymmetricZeroSumGrid;

/**
 * A211718 Number of (n+1)X(n+1) -11..11 symmetric matrices with every 2X2 subblock having sum zero and two, three or four distinct values.
 * or four distinct values.
 * @author Gregory Morse
 */
public class A211718 extends LambdaSequence {

  /** Construct the sequence. */
  public A211718() {
    super(1, new SymmetricZeroSumGrid(11, 2, 3, 4)::square);
  }
}
