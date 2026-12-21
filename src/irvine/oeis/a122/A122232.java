package irvine.oeis.a122;

import irvine.oeis.CatalanTreeIteration;

/**
 * A122232 a(n) = A014486(A122231(n)).
 * @author Gregory Morse
 */
public class A122232 extends CatalanTreeIteration {

  /** Construct the sequence. */
  public A122232() {
    super(1, 4, Mode.BREADTH_FIRST);
  }
}
