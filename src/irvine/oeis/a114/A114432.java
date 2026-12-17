package irvine.oeis.a114;

import irvine.oeis.PartialProductSequence;
import irvine.oeis.a014.A014613;
import irvine.oeis.prime.PrimeSubsequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A114432 Primes of the form 1 + product of the first k 4-almost primes A014613.
 * @author Georg Fischer
 */
public class A114432 extends PrimeSubsequence {

  /** Construct the sequence. */
  public A114432() {
    super(new SimpleTransformSequence(new PartialProductSequence(1, new A014613()), k -> k.add(1)));
  }
}
