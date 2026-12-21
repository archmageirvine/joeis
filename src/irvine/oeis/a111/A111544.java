package irvine.oeis.a111;

import irvine.oeis.triangle.Inverse;

/**
 * A111544 Triangular matrix T, read by rows, that satisfies: SHIFT_LEFT(column 0 of T^p) = p*(column p+3 of T), or [T^p](m,0) = p*T(p+m,p+3) for all m&gt;=1 and p&gt;=-3.
 * @author Gregory Morse
 */
public class A111544 extends Inverse {

  /** Construct the sequence. */
  public A111544() {
    super(0, new A111548());
  }
}
