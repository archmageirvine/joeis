package irvine.oeis.a182;

import irvine.oeis.triangle.CentralTermSequence;

/**
 * A182016 Central coefficients of triangle A182013.
 * @author Gregory Morse
 */
public class A182016 extends CentralTermSequence {

  /** Construct the sequence. */
  public A182016() {
    super(0, new A182013());
  }
}
