package irvine.oeis.a217;

import irvine.math.function.Functions;
import irvine.oeis.transform.SingleTransformSequence;

/**
 * A217433 13-adic valuation of A217431.
 * @author Gregory Morse
 */
public class A217433 extends SingleTransformSequence {

  /** Construct the sequence. */
  public A217433() {
    super(1, (term, n) -> Functions.VALUATION.z(term, 13), "", new A217431());
  }
}
