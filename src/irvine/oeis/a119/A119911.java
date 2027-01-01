package irvine.oeis.a119;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A119911 Natural numbers with number of divisors not equal to a Lucas number.
 * @author Gregory Morse
 */
public class A119911 extends FilterSequence {

  /** Construct the sequence. */
  public A119911() {
    super(1, new A000027(), n -> !Predicates.LUCAS.is(Functions.SIGMA0.z(n)));
  }
}
