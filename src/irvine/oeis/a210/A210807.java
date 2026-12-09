package irvine.oeis.a210;

import irvine.oeis.ColorOrbitBlockArray;
import irvine.oeis.LambdaSequence;

/**
 * A210807 Number of (n+1)X(n+1) 0..2 symmetric matrices containing all values 0..2 with every 2X2 subblock having two distinct values, and new values 0..2 introduced in lower triangle row major order.
 * two distinct values, and new values 0..2 introduced in lower triangle row major order.
 * @author Gregory Morse
 */
public class A210807 extends LambdaSequence {

  /** Construct the sequence. */
  public A210807() {
    super(1, new ColorOrbitBlockArray(3, true, 2)::symmetricSquare);
  }
}
