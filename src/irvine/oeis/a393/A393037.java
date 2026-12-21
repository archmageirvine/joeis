package irvine.oeis.a393;

import irvine.math.z.Z;

/**
 * A393037 Number of permutations on n letters with cycle type set [k] for some k, row sums of A393036 and A392215.
 * @author Gregory Morse
 */
public class A393037 extends A393036 {

  @Override
  public Z next() {
    Z sum = Z.ZERO;
    for (final Z t : nextRow()) {
      sum = sum.add(t);
    }
    return sum;
  }
}
