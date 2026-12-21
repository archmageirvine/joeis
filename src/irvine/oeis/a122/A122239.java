package irvine.oeis.a122;

import irvine.oeis.CatalanTreeIteration;

/**
 * A122239 a(n) = A014486(A122238(n)).
 * @author Gregory Morse
 */
public class A122239 extends CatalanTreeIteration {

  /** Construct the sequence. */
  public A122239() {
    super(1, 7, Mode.BREADTH_FIRST);
  }
}
