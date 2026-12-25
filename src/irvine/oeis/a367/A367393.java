package irvine.oeis.a367;

import irvine.oeis.a103.A103136;
import irvine.oeis.triangle.CentralTermSequence;

/**
 * A367393 a(n) = A103136(2*n, n), the central terms of the inverse of the Delannoy triangle.
 * @author Gregory Morse
 */
public class A367393 extends CentralTermSequence {

  /** Construct the sequence. */
  public A367393() {
    super(0, new A103136());
  }
}
