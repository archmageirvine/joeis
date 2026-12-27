package irvine.oeis.a217;

import irvine.math.z.Z;
import irvine.oeis.ConsecutiveWindowSums;
import irvine.oeis.PrependSequence;

/**
 * A217843 Numbers which are the sum of one or more consecutive nonnegative cubes.
 * @author Gregory Morse
 */
public class A217843 extends PrependSequence {

  /** Construct the sequence. */
  public A217843() {
    super(1, new ConsecutiveWindowSums(n -> Z.valueOf(n).pow(3), 1, 1, 1), 0);
  }
}
