package irvine.oeis.a332;

import irvine.oeis.LambdaSequence;
import irvine.oeis.triangle.WythoffRows;

/**
 * A332937 a(n) is the greatest common divisor of the first two terms of row n of the Wythoff array (A035513).
 * @author Gregory Morse
 */
public class A332937 extends LambdaSequence {

  /** Construct the sequence. */
  public A332937() {
    super(1, WythoffRows::rowGcd);
  }
}
