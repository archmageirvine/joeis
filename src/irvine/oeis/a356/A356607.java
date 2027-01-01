package irvine.oeis.a356;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * A356607 Number of strict integer partitions of n with at least one neighborless part.
 * @author Gregory Morse
 */
public class A356607 extends A356606 {

  private int mN = -1;

  @Override
  public Z next() {
    return Functions.DISTINCT_PARTITIONS.z(++mN).subtract(super.next());
  }
}
