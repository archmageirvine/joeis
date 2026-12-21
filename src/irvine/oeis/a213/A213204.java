package irvine.oeis.a213;

import irvine.math.z.Z;
import irvine.oeis.CollatzStatistic;

/**
 * A213204 Number of terms of the Collatz (3x+1) trajectory of n that are greater than or equal to n.
 * @author Gregory Morse
 */
public class A213204 extends CollatzStatistic {

  /** Construct the sequence. */
  public A213204() {
    super(orbit -> Z.valueOf(orbit.stream().filter(x -> x.compareTo(orbit.get(0)) >= 0).count()));
  }
}
