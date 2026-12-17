package irvine.oeis.a353;

import irvine.math.z.Z;
import irvine.oeis.PartitionStatisticRows;

/**
 * A353741 Irregular triangle read by rows where T(n,k) is the number of integer partitions of n with product k, all zeros removed.
 * @author Gregory Morse
 */
public class A353741 extends PartitionStatisticRows {

  /** Construct the sequence. */
  public A353741() {
    super(0, 0, true, p -> {
      Z product = Z.ONE;
      for (final int v : p) {
        product = product.multiply(v);
      }
      return product;
    });
  }
}
