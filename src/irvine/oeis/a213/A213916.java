package irvine.oeis.a213;

import irvine.math.z.Z;
import irvine.oeis.CollatzStatistic;

/**
 * A213916 Sum of all odd numbers in Collatz (3x+1) trajectory of n.
 * @author Gregory Morse
 */
public class A213916 extends CollatzStatistic {

  /** Construct the sequence. */
  public A213916() {
    super(orbit -> orbit.stream().filter(Z::isOdd).reduce(Z.ZERO, Z::add));
  }
}
