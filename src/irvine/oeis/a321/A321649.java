package irvine.oeis.a321;

import java.util.Arrays;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.HeinzWords;

/**
 * A321649 Irregular triangle whose n-th row is the conjugate of the integer partition with Heinz number n.
 * @author Gregory Morse
 */
public class A321649 extends HeinzWords {

  /** Construct the sequence. */
  public A321649() {
    super(1, A321649::row);
  }

  private static Z[] row(final int[] p) {
    final int[] conjugate = IntegerPartition.dual(p);
    return Arrays.stream(conjugate).mapToObj(Z::valueOf).toArray(Z[]::new);
  }
}
