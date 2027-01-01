package irvine.oeis.a285;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A285812 Primes equal to a centered 9-gonal number plus 1.
 * @author Gregory Morse
 */
public class A285812 extends FilterSequence {

  /** Construct the sequence. */
  public A285812() {
    super(1, new SimpleTransformSequence(0, new A000217(), t -> t.multiply(9).add(2)), n -> n.isProbablePrime());
  }
}
