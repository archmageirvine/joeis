package irvine.oeis.a132;

import irvine.oeis.a112.A112886;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A132895 Even numbers for which all divisors, with the exception of 1 and 2, are isolated. A positive divisor, k, of n is isolated if neither (k-1) nor (k+1) divides n.
 * @author Gregory Morse
 */
public class A132895 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A132895() {
    super(1, new A112886(), t -> t.multiply(2));
  }
}
