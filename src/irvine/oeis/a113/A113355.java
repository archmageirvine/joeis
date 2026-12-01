package irvine.oeis.a113;

import irvine.oeis.triangle.Product;

/**
 * A113355 Triangle T, read by rows, equal to the matrix square of triangle A113350, where T transforms column k of T into column k+1 of T.
 * @author Gregory Morse
 */
public class A113355 extends Product {

  /** Construct the sequence. */
  public A113355() {
    super(new A113350(), new A113350());
  }
}
