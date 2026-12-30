package irvine.oeis.a402;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterNumberSequence;

/**
 * A402669 Odd numbers x such that A007947(x) and x/A007947(x) are both composite.
 * @author Gregory Morse
 */
public class A402669 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A402669() {
    super(1, 1, 2, n -> {
      final long rad = Functions.RAD.l(n);
      return Predicates.COMPOSITE.is(rad) && Predicates.COMPOSITE.is(n / rad);
    });
  }
}
