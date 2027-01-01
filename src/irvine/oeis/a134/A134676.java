package irvine.oeis.a134;

import irvine.oeis.a127.A127172;
import irvine.oeis.a127.A127648;
import irvine.oeis.triangle.Product;

/**
 * A134676 Triangle read by rows: A127172 * A127648 as infinite lower triangular matrices.
 * @author Gregory Morse
 */
public class A134676 extends Product {

  /** Construct the sequence. */
  public A134676() {
    super(1, new A127172(), new A127648());
  }
}
