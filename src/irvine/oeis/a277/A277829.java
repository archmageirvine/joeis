package irvine.oeis.a277;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.HankelTransformSequence;

/**
 * A277829 First Series of Hankel determinants based on squares of Catalan numbers.
 * @author Gregory Morse
 */
public class A277829 extends HankelTransformSequence {

  /** Construct the sequence. */
  public A277829() {
    super(0, new LambdaSequence(0, n -> Functions.CATALAN.z(n + 1).square()));
  }
}
