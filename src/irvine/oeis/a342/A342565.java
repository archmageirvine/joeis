package irvine.oeis.a342;

import irvine.oeis.FilterSequence;
import irvine.oeis.a123.A123921;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A342565 Numbers k such that 6*k - 1 is a prime that can be written as p*q - 2, with p and q being consecutive primes.
 * @author Gregory Morse
 */
public class A342565 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A342565() {
    super(1, new FilterSequence(1, new A123921(), p -> p.mod(6) == 5), p -> p.add(1).divide(6));
  }
}
