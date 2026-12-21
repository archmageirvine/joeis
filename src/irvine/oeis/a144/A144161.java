package irvine.oeis.a144;

import irvine.math.z.Z;

/**
 * A144161 Triangle read by rows: T(n,k) = number of simple graphs on n labeled nodes with k edges that are node-disjoint unions of undirected cycle subgraphs.
 * @author Gregory Morse
 */
public class A144161 extends A144163 {

  @Override
  protected Z trees(final int n) {
    return n == 1 ? Z.ONE : Z.ZERO;
  }
}
