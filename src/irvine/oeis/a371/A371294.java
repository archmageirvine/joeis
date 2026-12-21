package irvine.oeis.a371;

import irvine.math.partition.PartitionConnectivity;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.base.BinaryIndexRows;

/**
 * A371294 Numbers whose binary indices are connected and pairwise indivisible, where two numbers are connected iff they have a common factor. A hybrid ranking sequence for connected antichains of multisets.
 * @author Gregory Morse
 */
public class A371294 extends FilterSequence {

  /** Construct the sequence. */
  public A371294() {
    super(1, new A000027(), n -> {
      final int[] p = BinaryIndexRows.indices(n);
      return PartitionConnectivity.antichain(p, false) && PartitionConnectivity.connected(p);
    });
  }
}
