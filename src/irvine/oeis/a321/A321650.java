package irvine.oeis.a321;

import java.util.Arrays;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.HeinzWords;

/**
 * A321650 Irregular triangle whose n-th row is the reversed conjugate of the integer partition with Heinz number n.
 * @author Gregory Morse
 */
public class A321650 extends HeinzWords {

  /** Construct the sequence. */
  public A321650() {
    super(1, A321650::row);
  }

  private static Z[] row(final int[] p) {
    final int[] conjugate = IntegerPartition.dual(p);
    Arrays.sort(conjugate);
    return Arrays.stream(conjugate).mapToObj(Z::valueOf).toArray(Z[]::new);
  }
}
