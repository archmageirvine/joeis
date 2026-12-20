package irvine.oeis.a120;

import irvine.oeis.Combiner;
import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002110;
import irvine.oeis.a007.A007504;

/**
 * A120851 Numbers n such that n is prime and is equal to the product of the first k primes minus the sum of the first k primes, for some k.
 * @author Georg Fischer
 */
public class A120851 extends FilterSequence {

  /** Construct the sequence. */
  public A120851() {
    super(1, new Combiner(new A002110(), new A007504(), Combiner.SUBTRACT), PRIME);
  }
}
