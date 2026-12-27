package irvine.oeis.a130;

import irvine.math.z.Z;
import irvine.oeis.ConsecutiveWindowSums;

/**
 * A130052 Numbers that are the sum of one or more consecutive squares in more than one way.
 * @author Gregory Morse
 */
public class A130052 extends ConsecutiveWindowSums {

  /** Construct the sequence. */
  public A130052() {
    super(n -> Z.valueOf(n).pow(2), 1, 1, 2);
  }
}
