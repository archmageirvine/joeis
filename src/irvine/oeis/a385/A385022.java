package irvine.oeis.a385;

import irvine.math.z.Z;
import irvine.oeis.RadialPythagoreanTriples;

/**
 * A385022 Table read by rows: row n is the unique primitive Pythagorean triple (a,b,c) such that (a-b+c)/2 = A002378(n) and its long leg and hypotenuse are consecutive natural numbers.
 * @author Gregory Morse
 */
public class A385022 extends RadialPythagoreanTriples {

  /** Construct the sequence. */
  public A385022() {
    super(1, n -> Z.valueOf(n).multiply(n + 1).multiply2().subtract(1));
  }
}
