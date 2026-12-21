package irvine.oeis.a319;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.a215.A215366;

/**
 * A319226 Irregular triangle where T(n,k) is the number of acyclic spanning subgraphs of a cycle graph, where the sizes of the connected components are given by the integer partition with Heinz number A215366(n,k).
 * @author Gregory Morse
 */
public class A319226 extends A215366 {

  /** Construct the sequence. */
  public A319226() {
    super(1);
  }

  @Override
  protected Z entry(final int n, final int[] p, final Z h) {
    return IntegerPartition.multiplicity(p).multiply(n).divide(p.length);
  }
}
