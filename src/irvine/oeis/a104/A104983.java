package irvine.oeis.a104;

import irvine.oeis.a000.A000012;

/**
 * A104983 Row sums of triangular matrix T = A104980 which satisfies: SHIFT_LEFT(column 0 of T^p) = p*(column p+1 of T).
 * @author Gregory Morse
 */
public class A104983 extends A104981 {

  /** Construct the sequence. */
  public A104983() {
    super(new A000012(), 0);
  }
}
