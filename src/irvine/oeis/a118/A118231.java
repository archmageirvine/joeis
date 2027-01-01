package irvine.oeis.a118;

import irvine.oeis.triangle.Product;

/**
 * A118231 Triangle, read by rows, equal to the matrix square of triangle A118229.
 * @author Gregory Morse
 */
public class A118231 extends Product {

  /** Construct the sequence. */
  public A118231() {
    super(1, new A118229(), new A118229());
  }
}
