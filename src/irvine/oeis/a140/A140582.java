package irvine.oeis.a140;

import irvine.oeis.a000.A000012;
import irvine.oeis.triangle.Product;

/**
 * A140582 Triangle read by rows, A000012 * A140581.
 * @author Gregory Morse
 */
public class A140582 extends Product {

  /** Construct the sequence. */
  public A140582() {
    super(0, new A000012(), new A140581());
  }
}
