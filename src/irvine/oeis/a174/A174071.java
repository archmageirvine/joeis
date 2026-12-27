package irvine.oeis.a174;

import irvine.math.z.Z;
import irvine.oeis.ConsecutiveWindowSums;

/**
 * A174071 Numbers that can be written as a sum of at least 4 consecutive positive squares.
 * @author Gregory Morse
 */
public class A174071 extends ConsecutiveWindowSums {

  /** Construct the sequence. */
  public A174071() {
    super(n -> Z.valueOf(n).pow(2), 1, 4, 1);
  }
}
