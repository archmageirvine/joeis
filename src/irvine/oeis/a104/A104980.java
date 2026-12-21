package irvine.oeis.a104;

import irvine.oeis.triangle.Inverse;

/**
 * A104980 Triangular matrix T, read by rows, that satisfies: SHIFT_LEFT(column 0 of T^p) = p*(column p+1 of T), or [T^p](m,0) = p*T(p+m,p+1) for all m&gt;=1 and p&gt;=-1.
 * @author Gregory Morse
 */
public class A104980 extends Inverse {

  /** Construct the sequence. */
  public A104980() {
    super(0, new A104984());
  }
}
