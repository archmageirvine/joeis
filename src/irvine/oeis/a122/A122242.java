package irvine.oeis.a122;

import irvine.oeis.a082.CatalanTreeIteration;

/**
 * A122242 a(n) = A014486(A122241(n)).
 * @author Gregory Morse
 */
public class A122242 extends CatalanTreeIteration {

  /** Construct the sequence. */
  public A122242() {
    super(1, 4, Mode.REFLECTED_PREORDER);
  }
}
