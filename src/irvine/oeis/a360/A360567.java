package irvine.oeis.a360;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A360567 Primes p such that the nearest integer to sqrt(p) is also prime.
 * @author Gregory Morse
 */
public class A360567 extends FilterSequence {

  /** Construct the sequence. */
  public A360567() {
    super(1, new A000040(), n ->
      (n.subtract(n.sqrt().square()).compareTo(n.sqrt()) > 0 ? n.sqrt()
        .add(1) : n.sqrt()).abs().isProbablePrime());
  }
}
