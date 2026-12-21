package irvine.oeis.a122;

import irvine.oeis.CatalanTreeIteration;

/**
 * A122235 a(n) = A014486(A122234(n)).
 * @author Gregory Morse
 */
public class A122235 extends CatalanTreeIteration {

  /** Construct the sequence. */
  public A122235() {
    super(1, 5, Mode.BREADTH_FIRST);
  }
}
