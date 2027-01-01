package irvine.oeis.a161;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A161350 Numbers with property that the digital sum times the product of the digits is a square.
 * @author Gregory Morse
 */
public class A161350 extends FilterSequence {

  /** Construct the sequence. */
  public A161350() {
    super(1, new A000027(), n -> Predicates.SQUARE.is(Functions.DIGIT_SUM.z(n).multiply(Functions.DIGIT_PRODUCT.z(n))));
  }
}
