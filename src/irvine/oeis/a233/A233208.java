package irvine.oeis.a233;

import irvine.math.cr.CR;
import irvine.oeis.LambdaSequence;

/**
 * A233208 A measure of quality (the higher the better) for the approximation to e by rationals A022852(n)/n.
 * @author Gregory Morse
 */
public class A233208 extends LambdaSequence {

  /** Construct the sequence. */
  public A233208() {
    super(1, n -> CR.E.multiply(n).subtract(CR.E.multiply(n).round()).abs().inverse().floor());
  }
}
