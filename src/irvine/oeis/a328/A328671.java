package irvine.oeis.a328;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.partition.PartitionConnectivity;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.base.BinaryIndexRows;

/**
 * A328671 Numbers whose binary indices are relatively prime and pairwise indivisible.
 * @author Gregory Morse
 */
public class A328671 extends FilterSequence {

  /** Construct the sequence. */
  public A328671() {
    super(1, new A000027(), n -> {
      final int[] p = BinaryIndexRows.indices(n);
      return PartitionConnectivity.antichain(p, false) && Arrays.stream(p).reduce(0, (a, b) -> Functions.GCD.i(a, b)) == 1;
    });
  }
}
