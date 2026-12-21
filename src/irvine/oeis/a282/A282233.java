package irvine.oeis.a282;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.HankelTransformSequence;

/**
 * A282233 First series of Hankel determinants based on the products of neighboring Bell numbers.
 * @author Gregory Morse
 */
public class A282233 extends HankelTransformSequence {

  /** Construct the sequence. */
  public A282233() {
    super(0, new LambdaSequence(0, n -> Functions.BELL.z(n).multiply(Functions.BELL.z(n + 1))));
  }
}
