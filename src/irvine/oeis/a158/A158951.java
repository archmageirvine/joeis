package irvine.oeis.a158;

import irvine.oeis.a051.A051731;
import irvine.oeis.triangle.Product;

/**
 * A158951 Triangle read by rows, A051731 * A158948.
 * @author Gregory Morse
 */
public class A158951 extends Product {

  /** Construct the sequence. */
  public A158951() {
    super(1, new A051731(), new A158948());
  }
}
