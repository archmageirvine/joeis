package irvine.oeis.a382;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.closure.PrimeMultiplicativeClosureSequence;

/**
 * A382546 Positive integers whose prime factors are all in A219528.
 * @author Gregory Morse
 */
public class A382546 extends PrimeMultiplicativeClosureSequence {

  /** Construct the sequence. */
  public A382546() {
    super(1, new FilterSequence(1, new A000040(), p -> Predicates.SMOOTH.is(3, p.subtract(1)) || Predicates.SMOOTH.is(3,
      p.add(1))));
  }
}
