package irvine.oeis.a369;

import irvine.math.function.Functions;
import irvine.oeis.RadialPythagoreanTriples;

/**
 * A369493 Table read by rows: row n is the unique primitive Pythagorean triple (a,b,c) such that (a-b+c)/2 = prime(n) and the short leg "a" is odd.
 * @author Gregory Morse
 */
public class A369493 extends RadialPythagoreanTriples {

  /** Construct the sequence. */
  public A369493() {
    super(1, n -> Functions.PRIME.z(n).multiply2().subtract(1));
  }
}
