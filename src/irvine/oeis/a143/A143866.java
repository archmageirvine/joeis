package irvine.oeis.a143;

import irvine.oeis.a000.A000041;
import irvine.oeis.triangle.Eigentriangle;

/**
 * A143866 Eigentriangle of A027293.
 * @author Gregory Morse
 */
public class A143866 extends Eigentriangle {

  /** Construct the sequence. */
  public A143866() {
    super(1, new A000041(), Input.COLUMN);
  }
}
