package irvine.oeis.a321;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A321881 Numbers whose sum and product of digits are cubes.
 * @author Gregory Morse
 */
public class A321881 extends FilterSequence {

  /** Construct the sequence. */
  public A321881() {
    super(1, new A001477(), n -> Predicates.CUBE.is(Functions.DIGIT_SUM.z(n)) && Predicates.CUBE.is(Functions.DIGIT_PRODUCT.z(n)));
  }
}
