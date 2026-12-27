package irvine.oeis.a203;

import irvine.oeis.transform.TriangularDivisorSequence;

/**
 * A203468 Numbers that have a unique triangular proper divisor greater than 1.
 * @author Gregory Morse
 */
public class A203468 extends TriangularDivisorSequence {

  /** Construct the sequence. */
  public A203468() {
    super(Rule.UNIQUE_PROPER);
  }
}
