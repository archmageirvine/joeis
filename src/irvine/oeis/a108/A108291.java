package irvine.oeis.a108;

import irvine.oeis.a007.A007318;
import irvine.oeis.triangle.Product;

/**
 * A108291 Triangle, read by rows, resulting from the matrix product of triangle A108267 with Pascal's triangle (A007318).
 * @author Gregory Morse
 */
public class A108291 extends Product {

  /** Construct the sequence. */
  public A108291() {
    super(0, new A108267(), new A007318());
  }
}
