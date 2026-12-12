package irvine.oeis.a122;

import irvine.oeis.a082.CatalanTreeIteration;

/**
 * A122245 a(n) = A014486(A122244(n)).
 * @author Gregory Morse
 */
public class A122245 extends CatalanTreeIteration {

  /** Construct the sequence. */
  public A122245() {
    super(1, 5, Mode.REFLECTED_PREORDER);
  }
}
