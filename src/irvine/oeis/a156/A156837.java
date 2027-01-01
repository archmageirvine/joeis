package irvine.oeis.a156;

import irvine.oeis.a051.A051731;
import irvine.oeis.triangle.Product;

/**
 * A156837 Triangle read by rows, A051731 * A156348.
 * @author Gregory Morse
 */
public class A156837 extends Product {

  /** Construct the sequence. */
  public A156837() {
    super(1, new A051731(), new A156348());
  }
}
