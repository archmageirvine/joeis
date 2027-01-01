package irvine.oeis.a175;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001358;

/**
 * A175731 Semiprimes m such that either 2m-1 or 2m+1 is prime, but not both.
 * @author Gregory Morse
 */
public class A175731 extends FilterSequence {

  /** Construct the sequence. */
  public A175731() {
    super(1, new A001358(), n -> n.multiply2().subtract(1).isProbablePrime() != n.multiply2().add(1).isProbablePrime());
  }
}
