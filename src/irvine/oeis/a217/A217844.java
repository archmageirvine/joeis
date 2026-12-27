package irvine.oeis.a217;

import irvine.math.z.Z;
import irvine.oeis.ConsecutiveWindowSums;
import irvine.oeis.PrependSequence;

/**
 * A217844 Numbers which are the sums of consecutive fourth powers.
 * @author Gregory Morse
 */
public class A217844 extends PrependSequence {

  /** Construct the sequence. */
  public A217844() {
    super(1, new ConsecutiveWindowSums(n -> Z.valueOf(n).pow(4), 1, 1, 1), 0);
  }
}
