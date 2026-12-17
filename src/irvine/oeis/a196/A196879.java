package irvine.oeis.a196;

import irvine.math.z.Z;
import irvine.oeis.partition.RadixPartitions;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A196879 Square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals: A(n,k) is the number of partitions of n^k into powers of k.
 * @author Gregory Morse
 */
public class A196879 extends UpperLeftTriangle {

  @Override
  public Z matrixElement(final int n, final int k) {
    return RadixPartitions.count(Z.valueOf(n).pow(k), k);
  }
}
