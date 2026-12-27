package irvine.oeis.a165;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A165805 Integers that start a trajectory x -&gt; A008619(x) which contains only primes until terminating at 2 or 3.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A165805 extends FiniteSequence {

  /** Construct the sequence. */
  public A165805() {
    super(1, FINITE, new Z[] {Z.TWO, Z.THREE});
    for (final Z p : new A165802().getInitTerms()) {
      add(p.multiply2());
      add(p.multiply2().add(1));
    }
  }
}
