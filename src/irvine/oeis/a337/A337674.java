package irvine.oeis.a337;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A337674 Numbers k whose prime divisors are all less than or equal to the number of divisors of k.
 * @author Gregory Morse
 */
public class A337674 extends FilterSequence {

  /** Construct the sequence. */
  public A337674() {
    super(1, new A000027(), k -> k.isOne() || Functions.GPF.z(k).compareTo(Functions.TAU.z(k)) <= 0);
  }
}
