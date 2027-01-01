package irvine.oeis.a348;

import irvine.math.z.Z;
import irvine.oeis.CollatzStatistic;

/**
 * A348006 Largest increment in the trajectory from n to 1 in the Collatz map (or 3x+1 problem), or -1 if no such trajectory exists.
 * @author Gregory Morse
 */
public class A348006 extends CollatzStatistic {

  /** Construct the sequence. */
  public A348006() {
    super(orbit -> orbit.stream().filter(k -> k.isOdd() && !k.isOne()).max(Z::compareTo).map(k -> k.multiply2().add(1)).orElse(Z.ZERO));
  }
}
