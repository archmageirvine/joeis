package irvine.oeis.a257;

import irvine.math.z.Z;
import irvine.oeis.HeinzWords;

/**
 * A257989 The crank of the partition having Heinz number n.
 * @author Gregory Morse
 */
public class A257989 extends HeinzWords {

  /** Construct the sequence. */
  public A257989() {
    super(2, A257989::row);
  }

  private static Z[] row(final int[] p) {
    if (p.length == 0) {
      return new Z[0];
    }
    int ones = 0;
    while (ones < p.length && p[p.length - 1 - ones] == 1) {
      ++ones;
    }
    if (ones == 0) {
      return new Z[] {Z.valueOf(p[0])};
    }
    int count = 0;
    while (count < p.length && p[count] > ones) {
      ++count;
    }
    return new Z[] {Z.valueOf(count - ones)};
  }
}
