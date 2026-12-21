package irvine.oeis.a340;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A340932 Numbers whose least prime index is odd. Heinz numbers of integer partitions whose last part is odd.
 * @author Gregory Morse
 */
public class A340932 extends FilterSequence {

  /** Construct the sequence. */
  public A340932() {
    super(1, new A000027().skip(), k -> Functions.PRIME_PI.z(Functions.LPF.z(k)).isOdd());
  }
}
