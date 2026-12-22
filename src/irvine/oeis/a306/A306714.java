package irvine.oeis.a306;

import irvine.oeis.CirculantPermanent;
import irvine.oeis.LambdaSequence;

/**
 * A306714 Permanent of the circulant matrix whose first row is given by the binary expansion of n.
 * @author Gregory Morse
 */
public class A306714 extends LambdaSequence {

  /** Construct the sequence. */
  public A306714() {
    super(0, CirculantPermanent::binaryDigits);
  }
}
