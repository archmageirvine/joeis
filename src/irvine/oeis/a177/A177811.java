package irvine.oeis.a177;

import irvine.math.function.Functions;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A177811 Sub-triangle of Eulerian numbers A008292, taking every 4th term of every 4th row.
 * @author Gregory Morse
 */
public class A177811 extends LambdaTriangle {

  /** Construct the sequence. */
  public A177811() {
    super(0, (n, k) -> Functions.EULERIAN1.z(4L * n + 1, 4L * k));
  }
}
