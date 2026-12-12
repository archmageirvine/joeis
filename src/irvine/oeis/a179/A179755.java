package irvine.oeis.a179;

import irvine.oeis.a082.CatalanTreeIteration;

/**
 * A179755 a(n) = A014486(A179754(n)).
 * @author Gregory Morse
 */
public class A179755 extends CatalanTreeIteration {

  /** Construct the sequence. */
  public A179755() {
    super(1, 6, Mode.REFLECTED_PREORDER);
  }
}
