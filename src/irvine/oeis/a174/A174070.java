package irvine.oeis.a174;

import irvine.math.z.Z;
import irvine.oeis.ConsecutiveWindowSums;

/**
 * A174070 Numbers that can be written as a sum of at least 3 consecutive squares.
 * @author Gregory Morse
 */
public class A174070 extends ConsecutiveWindowSums {

  /** Construct the sequence. */
  public A174070() {
    super(n -> Z.valueOf(n).pow(2), 1, 3, 1);
  }
}
