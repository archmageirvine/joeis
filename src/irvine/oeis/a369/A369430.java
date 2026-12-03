package irvine.oeis.a369;

import irvine.factor.util.PowerfulNumberUtils;
import irvine.oeis.a001.A001694;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A369430 Smallest number whose square is divisible by the n-th powerful number.
 * @author Gregory Morse
 */
public class A369430 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A369430() {
    super(1, new A001694(), PowerfulNumberUtils::squareMultipleRoot);
  }
}
