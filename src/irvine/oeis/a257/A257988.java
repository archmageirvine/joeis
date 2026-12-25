package irvine.oeis.a257;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.HeinzWords;

/**
 * A257988 Number of parts that are larger than the number of 1's in the partition having Heinz number n.
 * @author Gregory Morse
 */
public class A257988 extends HeinzWords {

  /** Construct the sequence. */
  public A257988() {
    super(A257988::count);
  }

  private static Z count(final int[] p) {
    final long ones = Arrays.stream(p).filter(v -> v == 1).count();
    return Z.valueOf(Arrays.stream(p).filter(v -> v > ones).count());
  }
}
