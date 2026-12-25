package irvine.oeis.a240;

import irvine.math.function.Functions;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A240236 Triangle read by rows: sum of digits of n in base k, for 2&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A240236 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A240236() {
    super(2, 2, 2, (n, k) -> Functions.DIGIT_SUM.z(k, n));
  }
}
