package irvine.oeis.a265;

import irvine.oeis.DifferenceSequence;

/**
 * A265908 a(n) = A255411(A265907(n)); also the first differences of A265907.
 * @author Gregory Morse
 */
public class A265908 extends DifferenceSequence {

  /** Construct the sequence. */
  public A265908() {
    super(1, new A265907());
  }
}
