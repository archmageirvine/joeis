package irvine.oeis.a228;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A228187 Positive numbers which when decremented by the product of their digits produce a square.
 * @author Gregory Morse
 */
public class A228187 extends FilterSequence {

  /** Construct the sequence. */
  public A228187() {
    super(1, new A000027(), n -> Predicates.SQUARE.is(n.subtract(Functions.DIGIT_PRODUCT.z(n))));
  }
}
