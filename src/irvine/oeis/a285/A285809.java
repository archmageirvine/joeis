package irvine.oeis.a285;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A285809 Primes equal to a centered triangular number plus 1.
 * @author Gregory Morse
 */
public class A285809 extends FilterSequence {

  /** Construct the sequence. */
  public A285809() {
    super(1, new SimpleTransformSequence(0, new A000217(), t -> t.multiply(3).add(2)), n -> n.isProbablePrime());
  }
}
