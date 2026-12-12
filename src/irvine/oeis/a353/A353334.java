package irvine.oeis.a353;

import irvine.math.function.Functions;
import irvine.math.partition.PrimeIndexPartition;
import irvine.oeis.RestrictedFactorizationSequence;
import irvine.oeis.a000.A000290;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A353334 Number of factorizations of the square of n into factors k &gt; 1 for which both A001222(k) and A056239(k) are even.
 * @author Gregory Morse
 */
public class A353334 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A353334() {
    super(1, new RestrictedFactorizationSequence(d -> (Functions.BIG_OMEGA.i(d) & 1) == 0
        && new PrimeIndexPartition(d).weight().isEven(), false), new A000290());
  }
}
