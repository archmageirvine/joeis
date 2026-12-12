package irvine.oeis.a179;

import irvine.oeis.a082.CatalanTreeIteration;

/**
 * A179757 a(n) = A014486(A179756(n)).
 * @author Gregory Morse
 */
public class A179757 extends CatalanTreeIteration {

  /** Construct the sequence. */
  public A179757() {
    super(1, 8, Mode.REFLECTED_PREORDER);
  }
}
