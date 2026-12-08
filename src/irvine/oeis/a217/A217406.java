package irvine.oeis.a217;

import irvine.math.function.Functions;
import irvine.oeis.transform.SingleTransformSequence;

/**
 * A217406 7-adic valuation of A217404.
 * @author Gregory Morse
 */
public class A217406 extends SingleTransformSequence {

  /** Construct the sequence. */
  public A217406() {
    super(1, (term, n) -> Functions.VALUATION.z(term, 7), "", new A217404());
  }
}
