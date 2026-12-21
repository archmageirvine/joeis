package irvine.oeis.a213;

import irvine.math.z.Z;
import irvine.oeis.CollatzStatistic;

/**
 * A213330 Minimum deviation from n in Collatz trajectory of n.
 * @author Gregory Morse
 */
public class A213330 extends CollatzStatistic {

  /** Construct the sequence. */
  public A213330() {
    super(orbit -> orbit.stream().skip(1).map(x -> x.subtract(orbit.get(0)).abs()).min(Z::compareTo).orElse(Z.ZERO));
  }
}
