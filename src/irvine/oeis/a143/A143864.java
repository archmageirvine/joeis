package irvine.oeis.a143;

import irvine.oeis.a000.A000290;
import irvine.oeis.triangle.Eigentriangle;

/**
 * A143864 Eigentriangle of A055461 (square subsequences decrescendo).
 * @author Gregory Morse
 */
public class A143864 extends Eigentriangle {

  /** Construct the sequence. */
  public A143864() {
    super(1, new A000290().skip(1), Input.COLUMN);
  }
}
