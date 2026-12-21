package irvine.oeis.a213;

import irvine.math.z.Z;
import irvine.oeis.CollatzStatistic;

/**
 * A213917 Difference between sum of all even and the sum of all odd numbers in Collatz (3x+1) trajectory of n.
 * @author Gregory Morse
 */
public class A213917 extends CollatzStatistic {

  /** Construct the sequence. */
  public A213917() {
    super(orbit -> orbit.stream().map(x -> x.isEven() ? x : x.negate()).reduce(Z.ZERO, Z::add));
  }
}
