package irvine.oeis.a322;

import irvine.math.z.Z;
import irvine.oeis.PrependSequence;
import irvine.oeis.a005.A005891;
import irvine.oeis.recur.ConsecutiveSumValues;

/**
 * A322638 Numbers that are sums of consecutive centered pentagonal numbers (A005891).
 * @author Gregory Morse
 */
public class A322638 extends ConsecutiveSumValues {

  /** Construct the sequence. */
  public A322638() {
    super(1, new PrependSequence(1, new A005891(), Z.ZERO), 1, k -> k > 0);
  }
}
