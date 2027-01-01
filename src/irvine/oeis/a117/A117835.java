package irvine.oeis.a117;

import irvine.oeis.FilterSequence;
import irvine.oeis.a307.A307714;

/**
 * A117835 Prime numbers for which the product of the digits is a noncomposite number.
 * @author Gregory Morse
 */
public class A117835 extends FilterSequence {

  /** Construct the sequence. */
  public A117835() {
    super(1, new A307714(), PRIME);
  }
}
