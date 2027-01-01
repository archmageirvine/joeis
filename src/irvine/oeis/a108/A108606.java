package irvine.oeis.a108;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001358;

/**
 * A108606 Semiprimes with prime sum of digits.
 * @author Gregory Morse
 */
public class A108606 extends FilterSequence {

  /** Construct the sequence. */
  public A108606() {
    super(1, new A001358(), n -> Predicates.PRIME.is(Functions.DIGIT_SUM.l(n)));
  }
}
