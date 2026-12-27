package irvine.oeis.a218;

import irvine.oeis.a181.A181144;
import irvine.oeis.triangle.CentralTermSequence;

/**
 * A218140 Central coefficients of triangle A181144.
 * @author Gregory Morse
 */
public class A218140 extends CentralTermSequence {

  /** Construct the sequence. */
  public A218140() {
    super(0, new A181144());
  }
}
