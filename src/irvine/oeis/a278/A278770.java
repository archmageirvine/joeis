package irvine.oeis.a278;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.HankelTransformSequence;

/**
 * A278770 Second series of Hankel determinants based on squares of Catalan numbers.
 * @author Gregory Morse
 */
public class A278770 extends HankelTransformSequence {

  /** Construct the sequence. */
  public A278770() {
    super(0, new LambdaSequence(0, n -> Functions.CATALAN.z(n + 2).square()));
  }
}
