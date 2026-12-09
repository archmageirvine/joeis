package irvine.oeis.a210;

import irvine.oeis.ColorOrbitBlockArray;
import irvine.oeis.LambdaSequence;

/**
 * A210836 Number of (n+1)X(n+1) 0..3 symmetric matrices with every 2X2 subblock having one, three or four distinct values, and new values 0..3 introduced in lower triangle row major order.
 * values, and new values 0..3 introduced in lower triangle row major order.
 * @author Gregory Morse
 */
public class A210836 extends LambdaSequence {

  /** Construct the sequence. */
  public A210836() {
    super(1, new ColorOrbitBlockArray(4, false, 1, 3, 4)::symmetricSquare);
  }
}
