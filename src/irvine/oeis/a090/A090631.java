package irvine.oeis.a090;

import irvine.math.function.Functions;
import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A090631 Given n boxes labeled 1..n, such that box i weighs 2i grams and can support a total weight of i grams; a(n) = number of stacks of boxes that can be formed such that no box is squashed.
 * @author Sean A. Irvine
 */
public class A090631 extends GfSequence {

  /** Construct the sequence. */
  public A090631() {
    super(0, SQ.inverse(SQ.multiply(SQ.square(SQ.oneMinusXToTheN(1)), Series.createProduct("1 - x^(2*3^k)", 0, k -> Functions.DIGIT_LENGTH.l(3, k)))));
  }
}
