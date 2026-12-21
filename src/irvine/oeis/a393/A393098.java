package irvine.oeis.a393;

import irvine.math.z.Z;
import irvine.oeis.a387.A387082;

/**
 * A393098 Number of partitions of [n] whose set of block sizes equals [k] for some k.
 * @author Gregory Morse
 */
public class A393098 extends A387082 {

  @Override
  public Z next() {
    Z sum = Z.ZERO;
    for (final Z t : nextRow()) {
      sum = sum.add(t);
    }
    return sum;
  }
}
