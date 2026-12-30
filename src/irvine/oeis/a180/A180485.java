package irvine.oeis.a180;

import irvine.math.function.Functions;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A180485 Lucas multiplication table as a triangle read by rows T(n, k) = L(n)L(k), with L(n) being a Lucas number (A000032).
 * @author Gregory Morse
 */
public class A180485 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A180485() {
    super(1, 1, 1, (n, k) -> Functions.LUCAS.z(n).multiply(Functions.LUCAS.z(k)));
  }
}
