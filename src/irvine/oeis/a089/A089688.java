package irvine.oeis.a089;

import irvine.math.z.Z;
import irvine.oeis.partition.RadixPartitions;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A089688 Table T(n,k), n&gt;=0 and k&gt;=1, read by antidiagonals; the k-th row is defined by : partitions of k*n into powers of k (with T(0,k) = 1).
 * @author Gregory Morse
 */
public class A089688 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A089688() {
    super(0, 1, 1);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    return RadixPartitions.count(Z.valueOf((long) n * k), k);
  }
}
