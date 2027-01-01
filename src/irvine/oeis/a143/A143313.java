package irvine.oeis.a143;

import irvine.oeis.a000.A000012;
import irvine.oeis.a130.A130540;
import irvine.oeis.triangle.Product;

/**
 * A143313 Triangle read by rows, A130540 * A000012, 1&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A143313 extends Product {

  /** Construct the sequence. */
  public A143313() {
    super(1, new A130540(), new A000012());
  }
}
