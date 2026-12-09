package irvine.oeis.a211;

import irvine.oeis.ColorOrbitBlockArray;
import irvine.oeis.LambdaSequence;

/**
 * A211106 1/4 the number of (n+1) X (n+1) 0..3 symmetric matrices with every 2 X 2 subblock having two or four distinct values.
 * distinct values.
 * @author Gregory Morse
 */
public class A211106 extends LambdaSequence {

  /** Construct the sequence. */
  public A211106() {
    super(1, new ColorOrbitBlockArray(4, 2, 4)::symmetricSquare);
  }
}
