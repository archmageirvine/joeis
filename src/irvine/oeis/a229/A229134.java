package irvine.oeis.a229;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000290;

/**
 * A229134 Square numbers that are the sum of two non-consecutive triangular numbers.
 * @author Gregory Morse
 */
public class A229134 extends FilterSequence {

  /** Construct the sequence. */
  public A229134() {
    super(1, new A000290(), n -> {
      // A second representation of 4m^2+1 as a sum of squares is needed
      // in addition to 1^2 + (2m)^2. All prime factors are 1 mod 4.
      return Predicates.COMPOSITE.is(n.multiply(4).add(1));
    });
  }
}
