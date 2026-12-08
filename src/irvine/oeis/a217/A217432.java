package irvine.oeis.a217;

import irvine.math.function.Functions;
import irvine.oeis.transform.SingleTransformSequence;

/**
 * A217432 3-adic valuation of A217431.
 * @author Gregory Morse
 */
public class A217432 extends SingleTransformSequence {

  /** Construct the sequence. */
  public A217432() {
    super(1, (term, n) -> Functions.VALUATION.z(term, 3), "", new A217431());
  }
}
