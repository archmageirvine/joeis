package irvine.oeis.a330;

import irvine.math.function.Functions;
import irvine.math.partition.DistinctPartsPartition;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A330216 Number of strict integer partitions of n whose product is a powerful number.
 * @author Gregory Morse
 */
public class A330216 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    return ++mN <= 1 ? Z.ZERO : DistinctPartsPartition.count(mN, p -> Predicates.SQUAREFUL.is(Functions.PRODUCT.z(p)));
  }
}
