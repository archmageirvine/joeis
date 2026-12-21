package irvine.oeis.a213;

import irvine.math.z.Z;
import irvine.oeis.CollatzStatistic;

/**
 * A213538 Maximum deviation from n in Collatz trajectory of n.
 * @author Gregory Morse
 */
public class A213538 extends CollatzStatistic {

  /** Construct the sequence. */
  public A213538() {
    super(orbit -> orbit.stream().skip(1).map(x -> x.subtract(orbit.get(0)).abs()).max(Z::compareTo).orElse(Z.ZERO));
  }
}
