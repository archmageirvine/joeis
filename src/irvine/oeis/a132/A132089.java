package irvine.oeis.a132;

import irvine.oeis.a034.A034851;
import irvine.oeis.triangle.Product;

/**
 * A132089 Triangle T, read by rows, equal to the matrix square of Losanitsch's triangle (A034851).
 * @author Gregory Morse
 */
public class A132089 extends Product {

  /** Construct the sequence. */
  public A132089() {
    super(0, new A034851(), new A034851());
  }
}
