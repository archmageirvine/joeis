package irvine.oeis.a213;

import irvine.math.z.Z;
import irvine.oeis.CollatzStatistic;

/**
 * A213909 Sum of all even numbers in Collatz (3x+1) trajectory of n.
 * @author Gregory Morse
 */
public class A213909 extends CollatzStatistic {

  /** Construct the sequence. */
  public A213909() {
    super(orbit -> orbit.stream().filter(Z::isEven).reduce(Z.ZERO, Z::add));
  }
}
