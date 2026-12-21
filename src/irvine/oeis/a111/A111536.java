package irvine.oeis.a111;

import irvine.oeis.triangle.Inverse;

/**
 * A111536 Triangular matrix T, read by rows, that satisfies: SHIFT_LEFT(column 0 of T^p) = p*(column p+2 of T), or [T^p](m,0) = p*T(p+m,p+2) for all m&gt;=1 and p&gt;=-2.
 * @author Gregory Morse
 */
public class A111536 extends Inverse {

  /** Construct the sequence. */
  public A111536() {
    super(0, new A111540());
  }
}
