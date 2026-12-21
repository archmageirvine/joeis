package irvine.oeis.a111;

import irvine.oeis.triangle.Inverse;

/**
 * A111553 Triangular matrix T, read by rows, that satisfies: SHIFT_LEFT(column 0 of T^p) = p*(column p+4 of T), or [T^p](m,0) = p*T(p+m,p+4) for all m&gt;=1 and p&gt;=-4.
 * @author Gregory Morse
 */
public class A111553 extends Inverse {

  /** Construct the sequence. */
  public A111553() {
    super(0, new A111559());
  }
}
