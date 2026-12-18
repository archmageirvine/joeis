package irvine.oeis.a217;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A217747 Numbers whose digits sum to a perfect number.
 * @author Georg Fischer
 */
public class A217747 extends FilterSequence {

  /** Construct the sequence. */
  public A217747() {
    super(1, new A000027(), k -> Predicates.PERFECT.is(Functions.DIGIT_SUM.l(k)));
  }
}
