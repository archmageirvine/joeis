package irvine.oeis.a332;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.base.BinaryRunLengthStatistic;

/**
 * A332017 a(n) is the sum of the squares of the lengths of the runs of consecutive equal digits in the binary representation of n.
 * @author Gregory Morse
 */
public class A332017 extends BinaryRunLengthStatistic {

  /** Construct the sequence. */
  public A332017() {
    super(0, Z.ZERO, runs -> Z.valueOf(Arrays.stream(runs).mapToLong(k -> (long) k * k).sum()));
  }
}
