package irvine.oeis.a344;

import irvine.math.z.Z;
import irvine.oeis.base.DigitMultisetSelector;

/**
 * A344825 Integers whose digit sum is prime and whose digit product is a perfect square &gt; 0.
 * @author Gregory Morse
 */
public class A344825 extends DigitMultisetSelector {

  /** Construct the sequence. */
  public A344825() {
    super(1, true, false, "123456789", (digits, sum, product) -> product.isSquare() && Z.valueOf(sum).isPrime());
  }
}
