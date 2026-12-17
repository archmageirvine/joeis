package irvine.oeis.a370;

import irvine.math.function.Functions;
import irvine.oeis.RadialPythagoreanTriples;

/**
 * A370763 Table read by rows: row n is the unique primitive Pythagorean triple (a,b,c) such that a = prime(n)*prime(n+1) and its long leg and hypotenuse are consecutive natural numbers.
 * @author Gregory Morse
 */
public class A370763 extends RadialPythagoreanTriples {

  /** Construct the sequence. */
  public A370763() {
    super(2, n -> Functions.PRIME.z(n).multiply(Functions.PRIME.z(n + 1)));
  }
}
