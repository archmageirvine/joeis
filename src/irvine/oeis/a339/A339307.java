package irvine.oeis.a339;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a228.A228553;

/**
 * A339307 Numbers k such that A228553(k) is prime.
 * @author Gregory Morse
 */
public class A339307 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A339307() {
    super(1, 1, new A228553(), ExactPrimePredicate::is);
  }
}
