package irvine.oeis.a218;

import irvine.oeis.a181.A181143;
import irvine.oeis.triangle.CentralTermSequence;

/**
 * A218139 Central coefficients of triangle A181143.
 * @author Gregory Morse
 */
public class A218139 extends CentralTermSequence {

  /** Construct the sequence. */
  public A218139() {
    super(0, new A181143());
  }
}
