package irvine.oeis.a285;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A285810 Primes equal to a centered pentagonal number plus 1.
 * @author Gregory Morse
 */
public class A285810 extends FilterSequence {

  /** Construct the sequence. */
  public A285810() {
    super(1, new SimpleTransformSequence(0, new A000217(), t -> t.multiply(5).add(2)), n -> n.isProbablePrime());
  }
}
