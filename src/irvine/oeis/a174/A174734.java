package irvine.oeis.a174;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A174734 Prime numbers n such that 2n-1 and 3n-2 are prime.
 * @author Gregory Morse
 */
public class A174734 extends FilterSequence {

  /** Construct the sequence. */
  public A174734() {
    super(1, new A000040(), n ->
      n.multiply(2).subtract(1).isProbablePrime() && n.multiply(3).subtract(2).isProbablePrime());
  }
}
