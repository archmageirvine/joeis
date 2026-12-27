package irvine.oeis.a322;

import irvine.math.z.Z;
import irvine.oeis.PrependSequence;
import irvine.oeis.a002.A002414;
import irvine.oeis.recur.ConsecutiveSumValues;

/**
 * A322653 Numbers that are sums of one or more consecutive octagonal pyramidal numbers (A002414).
 * @author Gregory Morse
 */
public class A322653 extends ConsecutiveSumValues {

  /** Construct the sequence. */
  public A322653() {
    super(1, new PrependSequence(1, new A002414(), Z.ZERO), 1, k -> k > 0);
  }
}
