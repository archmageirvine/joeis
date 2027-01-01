package irvine.oeis.a347;

import irvine.math.z.Z;
import irvine.oeis.CollatzStatistic;

/**
 * A347409 Longest run of halving steps in the trajectory from n to 1 in the Collatz map (or 3x+1 problem), or -1 if no such trajectory exists.
 * @author Gregory Morse
 */
public class A347409 extends CollatzStatistic {

  /** Construct the sequence. */
  public A347409() {
    super(orbit -> Z.valueOf(orbit.stream().mapToInt(Z::getLowestSetBit).max().orElse(0)));
  }
}
