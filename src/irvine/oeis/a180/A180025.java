package irvine.oeis.a180;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A180025 Prime numbers 3*n-2 such that n, 2*n-1 and 3*n-2 are prime.
 * @author Gregory Morse
 */
public class A180025 extends FilterSequence {

  /** Construct the sequence. */
  public A180025() {
    super(1, new A000040(), p -> p.mod(3) == 1 && p.add(2).divide(3).isProbablePrime() && p.multiply2().add(1).divide(3).isProbablePrime());
  }
}
