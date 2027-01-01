package irvine.oeis.a118;

import irvine.oeis.a054.A054431;
import irvine.oeis.triangle.Product;

/**
 * A118233 Triangle, read by rows, equal to the matrix square of triangle A054431.
 * @author Gregory Morse
 */
public class A118233 extends Product {

  /** Construct the sequence. */
  public A118233() {
    super(1, new A054431(), new A054431());
  }
}
