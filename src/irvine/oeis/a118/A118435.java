package irvine.oeis.a118;

import irvine.oeis.a007.A007318;
import irvine.oeis.triangle.Inverse;
import irvine.oeis.triangle.Product;

/**
 * A118435 Triangle T, read by rows, equal to the matrix product T = H*[C^-1]*H, where H is the self-inverse triangle A118433 and C is Pascal's triangle.
 * @author Gregory Morse
 */
public class A118435 extends Product {

  /** Construct the sequence. */
  public A118435() {
    super(0, new Product(0, new A118433(), new Inverse(0, new A007318())), new A118433());
  }
}
