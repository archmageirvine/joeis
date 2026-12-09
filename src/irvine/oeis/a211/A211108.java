package irvine.oeis.a211;

import irvine.oeis.ColorOrbitBlockArray;
import irvine.oeis.LambdaSequence;

/**
 * A211108 1/4 the number of (n+1)X(n+1) 0..3 symmetric matrices with every 2X2 subblock having one, three or four distinct values.
 * distinct values.
 * @author Gregory Morse
 */
public class A211108 extends LambdaSequence {

  /** Construct the sequence. */
  public A211108() {
    super(1, new ColorOrbitBlockArray(4, 1, 3, 4)::symmetricSquare);
  }
}
