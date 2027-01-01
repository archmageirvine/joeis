package irvine.oeis.a276;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001358;

/**
 * A276626 Semiprimes n such that (n-1)/3 is prime.
 * @author Gregory Morse
 */
public class A276626 extends FilterSequence {

  /** Construct the sequence. */
  public A276626() {
    super(1, new A001358(), n -> n.mod(3) == 1 && n.subtract(1).divide(3).isProbablePrime());
  }
}
