package irvine.oeis.a384;

import irvine.math.z.Z;
import irvine.oeis.RadialPythagoreanTriples;

/**
 * A384329 Table read by rows: row n is the unique primitive Pythagorean triple (a,b,c) such that (a-b+c)/2 = A000217(n) and its long leg and hypotenuse are consecutive natural numbers, n &gt;= 0.
 * @author Gregory Morse
 */
public class A384329 extends RadialPythagoreanTriples {

  /** Construct the sequence. */
  public A384329() {
    super(0, n -> Z.valueOf(n).multiply(n + 1).subtract(1));
  }
}
