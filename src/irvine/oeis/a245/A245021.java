package irvine.oeis.a245;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001358;

/**
 * A245021 Semiprimes whose digit sum is a perfect cube.
 * @author Gregory Morse
 */
public class A245021 extends FilterSequence {

  /** Construct the sequence. */
  public A245021() {
    super(1, new A001358(), n -> Predicates.CUBE.is(Functions.DIGIT_SUM.l(n)));
  }
}
