package irvine.oeis.a358;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.HeinzWords;

/**
 * A358195 Heinz number of the partial sums plus one of the reversed first differences of the prime indices of n.
 * @author Gregory Morse
 */
public class A358195 extends HeinzWords {

  /** Construct the sequence. */
  public A358195() {
    super(p -> Arrays.stream(A358172.row(p)).mapToObj(k -> Functions.PRIME.z(k)).reduce(Z.ONE, Z::multiply));
  }
}
