package irvine.oeis.a210;

import irvine.oeis.ColorOrbitBlockArray;
import irvine.oeis.LambdaSequence;

/**
 * A210822 Number of (n+1)X(n+1) 0..3 symmetric matrices containing all values 0..3 with every 2X2 subblock having three or four distinct values, and new values 0..3 introduced in lower triangle row major order.
 * three or four distinct values, and new values 0..3 introduced in lower triangle row major order.
 * @author Gregory Morse
 */
public class A210822 extends LambdaSequence {

  /** Construct the sequence. */
  public A210822() {
    super(1, new ColorOrbitBlockArray(4, true, 3, 4)::symmetricSquare);
  }
}
