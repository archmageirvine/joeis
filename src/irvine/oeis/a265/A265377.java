package irvine.oeis.a265;

import irvine.math.z.Z;
import irvine.oeis.ConsecutiveWindowSums;

/**
 * A265377 Sums of two or more consecutive positive cubes.
 * @author Gregory Morse
 */
public class A265377 extends ConsecutiveWindowSums {

  /** Construct the sequence. */
  public A265377() {
    super(n -> Z.valueOf(n).pow(3), 1, 2, 1);
  }
}
