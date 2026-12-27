package irvine.oeis.a191;

import irvine.oeis.triangle.CentralTermSequence;

/**
 * A191492 Central coefficients of triangle A191490.
 * @author Gregory Morse
 */
public class A191492 extends CentralTermSequence {

  /** Construct the sequence. */
  public A191492() {
    super(0, new A191490());
  }
}
