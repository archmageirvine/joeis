package irvine.oeis.a320;

import irvine.math.z.Z;
import irvine.oeis.PrependSequence;
import irvine.oeis.a016.A016754;
import irvine.oeis.recur.ConsecutiveSumValues;

/**
 * A320728 Numbers that are sums of consecutive odd squares (or centered octagonal numbers).
 * @author Gregory Morse
 */
public class A320728 extends ConsecutiveSumValues {

  /** Construct the sequence. */
  public A320728() {
    super(1, new PrependSequence(1, new A016754(), Z.ZERO), 1, k -> k > 0);
  }
}
