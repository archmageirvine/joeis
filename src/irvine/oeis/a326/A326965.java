package irvine.oeis.a326;

import irvine.oeis.transform.BinomialTransformSequence;

/**
 * A326965 Number of set-systems on n vertices where every covered vertex is the unique common element of some subset of the edges.
 * @author Gregory Morse
 */
public class A326965 extends BinomialTransformSequence {

  /** Construct the sequence. */
  public A326965() {
    super(0, new A326961(), 0);
  }
}
