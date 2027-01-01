package irvine.oeis.a124;

import irvine.oeis.FilterSequence;
import irvine.oeis.UnionSequence;
import irvine.oeis.a000.A000217;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A124110 Primes of the form A124080 (10 times triangular numbers) +- 1.
 * @author Gregory Morse
 */
public class A124110 extends FilterSequence {

  /** Construct the sequence. */
  public A124110() {
    super(1, new UnionSequence(
      new SimpleTransformSequence(1, new A000217().skip(1), t -> t.multiply(10).subtract(1)),
      new SimpleTransformSequence(1, new A000217().skip(1), t -> t.multiply(10).add(1))), n -> n.isProbablePrime());
  }
}
