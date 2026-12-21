package irvine.oeis.a143;

import irvine.oeis.a020.A020639;
import irvine.oeis.a054.A054525;
import irvine.oeis.triangle.VectorProduct;

/**
 * A143153 Triangle read by rows, A054525 * (A020639 * 0^(n-k)), 1&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A143153 extends VectorProduct {

  /** Construct the sequence. */
  public A143153() {
    super(1, new A054525(), new A020639());
  }
}
