package irvine.oeis.a366;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.QuotientSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a364.A364054;

/**
 * A366911 a(n) = (A364054(n+1) - A364054(n)) / prime(n) (where prime(n) denotes the n-th prime number).
 * @author Gregory Morse
 */
public class A366911 extends QuotientSequence {

  /** Construct the sequence. */
  public A366911() {
    super(1, new DifferenceSequence(new A364054()), new A000040());
  }
}
