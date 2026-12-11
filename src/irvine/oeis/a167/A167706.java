package irvine.oeis.a167;

import irvine.oeis.UnionSequence;
import irvine.oeis.a007.A007510;
import irvine.oeis.a014.A014574;

/**
 * A167706 The single or isolated numbers. The union of single (or isolated or non-twin) primes and single (or isolated or average of twin prime pairs) nonprimes.
 * @author Gregory Morse
 */
public class A167706 extends UnionSequence {

  /** Construct the sequence. */
  public A167706() {
    super(new A007510(), new A014574());
  }
}
