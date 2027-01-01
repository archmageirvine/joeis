package irvine.oeis.a379;

import irvine.oeis.triangle.CentralTermSequence;

/**
 * A379823 a(n) = (-1)^n * hypergeom([-n, n/2 + 1, n/2 + 1/2], [1, n + 2], 4). Central terms of A379907.
 * @author Gregory Morse
 */
public class A379823 extends CentralTermSequence {

  /** Construct the sequence. */
  public A379823() {
    super(0, new A379907());
  }
}
