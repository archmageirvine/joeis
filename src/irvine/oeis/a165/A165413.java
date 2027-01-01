package irvine.oeis.a165;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.base.BinaryRunLengthStatistic;

/**
 * A165413 a(n) is the number of distinct lengths of runs in the binary representation of n.
 * @author Gregory Morse
 */
public class A165413 extends BinaryRunLengthStatistic {

  /** Construct the sequence. */
  public A165413() {
    super(1, Z.ONE, runs -> Z.valueOf(Arrays.stream(runs).distinct().count()));
  }
}
