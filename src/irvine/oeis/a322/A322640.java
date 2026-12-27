package irvine.oeis.a322;

import irvine.math.z.Z;
import irvine.oeis.PrependSequence;
import irvine.oeis.a069.A069099;
import irvine.oeis.recur.ConsecutiveSumValues;

/**
 * A322640 Numbers that are sums of consecutive centered heptagonal numbers (A069099).
 * @author Gregory Morse
 */
public class A322640 extends ConsecutiveSumValues {

  /** Construct the sequence. */
  public A322640() {
    super(1, new PrependSequence(1, new A069099(), Z.ZERO), 1, k -> k > 0);
  }
}
