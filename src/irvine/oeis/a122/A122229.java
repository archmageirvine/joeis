package irvine.oeis.a122;

import irvine.oeis.a082.CatalanTreeIteration;

/**
 * A122229 a(n) = A014486(A122228(n)).
 * @author Gregory Morse
 */
public class A122229 extends CatalanTreeIteration {

  /** Construct the sequence. */
  public A122229() {
    super(0, 0, Mode.BREADTH_FIRST);
  }
}
