package irvine.oeis.a210;

import irvine.oeis.ColorOrbitBlockArray;
import irvine.oeis.LambdaSequence;

/**
 * A210819 Number of (n+1) X (n+1) 0..3 symmetric matrices containing all values 0..3 with every 2 X 2 subblock having one, two or three distinct values, and new values 0..3 introduced in lower triangle row major order.
 * having one, two or three distinct values, and new values 0..3 introduced in lower triangle row major order.
 * @author Gregory Morse
 */
public class A210819 extends LambdaSequence {

  /** Construct the sequence. */
  public A210819() {
    super(1, new ColorOrbitBlockArray(4, true, 1, 2, 3)::symmetricSquare);
  }
}
