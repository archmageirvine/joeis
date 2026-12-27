package irvine.oeis.a366;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a007.A007504;

/**
 * A366206 Numbers k such that the sum of the first k primes is the average of a twin prime pair.
 * @author Gregory Morse
 */
public class A366206 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A366206() {
    super(1, 1, new A007504().skip(1), t -> t.subtract(1).isProbablePrime() && t.add(1).isProbablePrime());
  }
}
