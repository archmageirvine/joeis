package irvine.oeis.a091;

import irvine.oeis.triangle.Product;

/**
 * A091604 Matrix square of triangle A091602.
 * @author Gregory Morse
 */
public class A091604 extends Product {

  /** Construct the sequence. */
  public A091604() {
    super(1, new A091602(), new A091602());
  }
}
