package irvine.oeis.a210;

import irvine.oeis.ColorOrbitBlockArray;
import irvine.oeis.LambdaSequence;

/**
 * A210821 Number of (n+1)X(n+1) 0..3 symmetric matrices containing all values 0..3 with every 2X2 subblock having one, two or four distinct values, and new values 0..3 introduced in lower triangle row major order.
 * one, two or four distinct values, and new values 0..3 introduced in lower triangle row major order.
 * @author Gregory Morse
 */
public class A210821 extends LambdaSequence {

  /** Construct the sequence. */
  public A210821() {
    super(1, new ColorOrbitBlockArray(4, true, 1, 2, 4)::symmetricSquare);
  }
}
