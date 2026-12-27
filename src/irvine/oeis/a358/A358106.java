package irvine.oeis.a358;

import irvine.oeis.Combiner;
import irvine.oeis.a027.A027751;
import irvine.oeis.a208.A208460;

/**
 * A358106 Quotient of the n-th divisible pair, where pairs are ordered first by sum and then by denominator.
 * @author Gregory Morse
 */
public class A358106 extends Combiner {

  /** Construct the sequence. */
  public A358106() {
    super(2, new A208460(), new A027751().skip(1), DIVIDE);
  }
}
