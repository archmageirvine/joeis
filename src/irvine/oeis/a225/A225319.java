package irvine.oeis.a225;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A225319 Prime numbers p such that p - (product of digits of p) is also prime.
 * @author Gregory Morse
 */
public class A225319 extends FilterSequence {

  /** Construct the sequence. */
  public A225319() {
    super(1, new A000040(), p -> p.subtract(Functions.DIGIT_PRODUCT.z(p)).isProbablePrime());
  }
}
