package irvine.oeis.a120;

import irvine.oeis.IntegerInradius;

/**
 * A120261 Number of primitive triangles with integer sides a&lt;=b&lt;=c and inradius n; primitive means gcd(a, b, c) = 1.
 * @author Gregory Morse
 */
public class A120261 extends IntegerInradius {

  /** Construct the sequence. */
  public A120261() {
    super(Statistic.COPRIME);
  }
}
