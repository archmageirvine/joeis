package irvine.oeis.a319;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.a215.A215366;

/**
 * A319193 Irregular triangle where T(n,k) is the number of permutations of the integer partition with Heinz number A215366(n,k).
 * @author Gregory Morse
 */
public class A319193 extends A215366 {

  /** Construct the sequence. */
  public A319193() {
    super(0);
  }

  @Override
  protected Z entry(final int n, final int[] p, final Z h) {
    return IntegerPartition.multiplicity(p);
  }
}
