package irvine.oeis.a210;

import irvine.oeis.ColorOrbitBlockArray;
import irvine.oeis.LambdaSequence;

/**
 * A210831 Number of (n+1) X (n+1) 0..3 symmetric matrices with every 2 X 2 subblock having two or three distinct values, and new values 0..3 introduced in lower triangle row major order.
 * values, and new values 0..3 introduced in lower triangle row major order.
 * @author Gregory Morse
 */
public class A210831 extends LambdaSequence {

  /** Construct the sequence. */
  public A210831() {
    super(1, new ColorOrbitBlockArray(4, false, 2, 3)::symmetricSquare);
  }
}
