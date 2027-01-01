package irvine.oeis.a089;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A089238 Numbers k such that 3*k^2/2 - 1 is a prime.
 * @author Gregory Morse
 */
public class A089238 extends FilterSequence {

  /** Construct the sequence. */
  public A089238() {
    super(1, new A000027(), k -> k.isEven() && k.square().multiply(3).divide2().subtract(1).isProbablePrime());
  }
}
