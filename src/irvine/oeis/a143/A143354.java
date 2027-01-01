package irvine.oeis.a143;

import irvine.oeis.a051.A051731;
import irvine.oeis.a128.A128407;
import irvine.oeis.triangle.Product;
import irvine.oeis.triangle.Triangle;
import irvine.oeis.triangle.UnitMatrixPowerTriangle;

/**
 * A143354 Triangle read by rows, (A051731)^4 * A128407, 1&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A143354 extends Product {

  /** Construct the sequence. */
  public A143354() {
    super(1, new UnitMatrixPowerTriangle(Triangle.asTriangle(new A051731()), 4), new A128407());
  }
}
