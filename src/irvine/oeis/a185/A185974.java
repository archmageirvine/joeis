package irvine.oeis.a185;

import irvine.math.Comparators;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.OrderedPartitionProfile;
import java.util.Arrays;

/**
 * A185974 Partitions in Abramowitz-Stegun order A036036 mapped one-to-one to positive integers.
 * @author Gregory Morse
 */
public class A185974 extends OrderedPartitionProfile {

  /** Construct the sequence. */
  public A185974() {
    super(0, Comparators.ABRAHAM_STEGUN, false,
            p -> Arrays.stream(p).mapToObj(Functions.PRIME::z).reduce(Z.ONE, Z::multiply));
  }
}
