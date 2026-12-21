package irvine.oeis.a340;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A340933 Numbers whose least prime index is even. Heinz numbers of integer partitions whose last part is even.
 * @author Gregory Morse
 */
public class A340933 extends FilterSequence {

  /** Construct the sequence. */
  public A340933() {
    super(1, new A000027().skip(), k -> Functions.PRIME_PI.z(Functions.LPF.z(k)).isEven());
  }
}
