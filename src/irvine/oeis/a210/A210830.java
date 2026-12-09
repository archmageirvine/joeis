package irvine.oeis.a210;

import irvine.oeis.ColorOrbitBlockArray;
import irvine.oeis.LambdaSequence;

/**
 * A210830 Number of (n+1)X(n+1) 0..3 symmetric matrices with every 2X2 subblock having one or three distinct values, and new values 0..3 introduced in lower triangle row major order.
 * values, and new values 0..3 introduced in lower triangle row major order.
 * @author Gregory Morse
 */
public class A210830 extends LambdaSequence {

  /** Construct the sequence. */
  public A210830() {
    super(1, new ColorOrbitBlockArray(4, false, 1, 3)::symmetricSquare);
  }
}
