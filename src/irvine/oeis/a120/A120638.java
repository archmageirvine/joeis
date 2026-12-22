package irvine.oeis.a120;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A120638 Primes such that their triple is not 2 away from a prime number.
 * @author Gregory Morse
 */
public class A120638 extends FilterSequence {

  /** Construct the sequence. */
  public A120638() {
    super(1, new A000040(), n ->
      (!n.multiply(3).subtract(2).isProbablePrime()) && (!n.multiply(3).add(2).isProbablePrime()));
  }
}
