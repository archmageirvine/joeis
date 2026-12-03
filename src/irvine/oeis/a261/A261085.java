package irvine.oeis.a261;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a155.A155043;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A261085 Number of steps needed to reach zero when starting from the n-th prime [i.e., setting k to A000040(n)] and repeatedly applying the map that replaces k with k - d(k), where d(k) is the number of divisors of k (A000005).
 * @author Gregory Morse
 */
public class A261085 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A261085() {
    super(1, DirectSequence.create(new A155043()), new A000040());
  }
}
