package irvine.oeis.a211;

import irvine.oeis.ColorOrbitBlockArray;
import irvine.oeis.LambdaSequence;

/**
 * A211103 a(n) is 1/4 the number of (n+1) X (n+1) 0..3 symmetric matrices with every 2 X 2 subblock having one or three distinct values.
 * three distinct values.
 * @author Gregory Morse
 */
public class A211103 extends LambdaSequence {

  /** Construct the sequence. */
  public A211103() {
    super(1, new ColorOrbitBlockArray(4, 1, 3)::symmetricSquare);
  }
}
