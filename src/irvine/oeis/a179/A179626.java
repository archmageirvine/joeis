package irvine.oeis.a179;

import irvine.math.function.Functions;
import irvine.oeis.a005.A005101;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A179626 Distance between the n-th abundant number and the nearest prime below it.
 * @author Gregory Morse
 */
public class A179626 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A179626() {
    super(1, new A005101(), n -> n.subtract(Functions.PREV_PRIME.z(n)));
  }
}
