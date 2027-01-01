package irvine.oeis.a121;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A121642 Numbers with composite sum of digits and prime sum of cubes of digits.
 * @author Gregory Morse
 */
public class A121642 extends FilterSequence {

  /** Construct the sequence. */
  public A121642() {
    super(1, new A000027(), n -> Predicates.COMPOSITE.is(Functions.DIGIT_SUM.z(n)) && Functions.DIGIT_SUM_CUBES.z(n).isProbablePrime());
  }
}
