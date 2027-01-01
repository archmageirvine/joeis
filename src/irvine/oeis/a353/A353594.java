package irvine.oeis.a353;

import irvine.oeis.a007.A007318;
import irvine.oeis.a352.A352687;
import irvine.oeis.triangle.Product;

/**
 * A353594 Triangle read by rows, T(n, k) = Sum_{j=0..n} binomial(j, k)*A352687(n, j).
 * @author Gregory Morse
 */
public class A353594 extends Product {

  /** Construct the sequence. */
  public A353594() {
    super(0, new A352687(), new A007318());
  }
}
