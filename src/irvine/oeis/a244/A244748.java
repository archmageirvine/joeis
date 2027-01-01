package irvine.oeis.a244;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A244748 Numbers k such that (product of digits of k)^2 + 1 is prime.
 * @author Gregory Morse
 */
public class A244748 extends FilterSequence {

  /** Construct the sequence. */
  public A244748() {
    super(1, new A000027(), n -> Functions.DIGIT_PRODUCT.z(n).square().add(1).isProbablePrime());
  }
}
