package irvine.oeis.a264;

import irvine.oeis.triangle.Inverse;

/**
 * A264429 Triangle read by rows, inverse Bell transform of Bell numbers.
 * @author Gregory Morse
 */
public class A264429 extends Inverse {

  /** Construct the sequence. */
  public A264429() {
    super(0, new A264428());
  }
}
