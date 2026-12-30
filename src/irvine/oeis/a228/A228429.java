package irvine.oeis.a228;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.transform.MappedSumCountSequence;

/**
 * A228429 Number of ways to write n =  x + y (x, y &gt; 0) with p(39, x) + p(40, y) prime, where p(m, k) denotes the m-gonal number (m-2)*k*(k-1)/2 + k.
 * @author Gregory Morse
 */
public class A228429 extends MappedSumCountSequence {

  /** Construct the sequence. */
  public A228429() {
    super(1, x -> Math.multiplyExact(37, Functions.TRIANGULAR.l(x - 1)) + x,
      y -> Math.multiplyExact(38, Functions.TRIANGULAR.l(y - 1)) + y, s -> Predicates.PRIME.is(s));
  }
}
