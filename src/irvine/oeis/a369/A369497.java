package irvine.oeis.a369;

import irvine.math.function.Functions;
import irvine.oeis.RadialPythagoreanTriples;

/**
 * A369497 Table read by rows: row n is the unique primitive Pythagorean triple (a,b,c) such that (a-b+c)/2 = prime(n+2) and whose short leg "a" is even.
 * @author Gregory Morse
 */
public class A369497 extends RadialPythagoreanTriples {

  /** Construct the sequence. */
  public A369497() {
    super(1, n -> Functions.PRIME.z(n + 2).subtract(1));
  }
}
