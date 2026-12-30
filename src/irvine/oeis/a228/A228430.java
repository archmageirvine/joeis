package irvine.oeis.a228;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.transform.MappedSumCountSequence;

/**
 * A228430 Number of ways to write n = x + y (x, y &gt; 0) with x^4 + y*(y+1)/2 prime.
 * @author Gregory Morse
 */
public class A228430 extends MappedSumCountSequence {

  /** Construct the sequence. */
  public A228430() {
    super(1, x -> Math.multiplyExact(x * x, x * x),
      y -> Functions.TRIANGULAR.l(y), s -> Predicates.PRIME.is(s));
  }
}
