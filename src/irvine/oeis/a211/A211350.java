package irvine.oeis.a211;

import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.a249.A249619;

/**
 * A211350 Refined triangle A124323: T(n,k) is the number of partitions of an n-set that are of type k (k-th integer partition, defined by A194602).
 * @author Gregory Morse
 */
public class A211350 extends A249619 {

  /** Construct the sequence. */
  public A211350() {
    setOffset(1);
    super.next(); // Skip the empty partition.
  }

  @Override
  protected Z compute(final int n, final int[] p) {
    return super.compute(n, p).multiply(IntegerPartition.multiplicity(p)).divide(Functions.FACTORIAL.z(p.length));
  }
}
