package irvine.oeis.a120;

import irvine.oeis.IntegerInradius;

/**
 * A120252 Number of primitive triangles with integer sides a&lt;=b&lt;=c and inradius n; primitive means gcd(a, b, c, n) = 1.
 * @author Gregory Morse
 */
public class A120252 extends IntegerInradius {

  /** Construct the sequence. */
  public A120252() {
    super(Statistic.PRIMITIVE);
  }
}
