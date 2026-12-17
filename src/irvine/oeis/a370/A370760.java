package irvine.oeis.a370;

import irvine.math.function.Functions;
import irvine.oeis.RadialPythagoreanTriples;

/**
 * A370760 Table read by rows: row n is the unique primitive Pythagorean triple (a,b,c) such that a = prime(n).
 * @author Gregory Morse
 */
public class A370760 extends RadialPythagoreanTriples {

  /** Construct the sequence. */
  public A370760() {
    super(2, Functions.PRIME::z);
  }
}
