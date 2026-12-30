package irvine.oeis.a248;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A248374 The integer partition a(n) (compare A194602) has only the non-one addends n+1 and 2.
 * @author Gregory Morse
 */
public class A248374 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    // Last partition of n+3 with smallest part 2, after the prefix containing ones.
    ++mN;
    return Functions.PARTITIONS.z(mN + 2).add(Functions.PARTITIONS.z(mN + 1)).subtract(Functions.PARTITIONS.z(mN)).subtract(1);
  }
}
