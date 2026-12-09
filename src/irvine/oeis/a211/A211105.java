package irvine.oeis.a211;

import irvine.oeis.ColorOrbitBlockArray;
import irvine.oeis.LambdaSequence;

/**
 * A211105 1/4 the number of (n+1)X(n+1) 0..3 symmetric matrices with every 2X2 subblock having one, two or three distinct values.
 * distinct values.
 * @author Gregory Morse
 */
public class A211105 extends LambdaSequence {

  /** Construct the sequence. */
  public A211105() {
    super(1, new ColorOrbitBlockArray(4, 1, 2, 3)::symmetricSquare);
  }
}
