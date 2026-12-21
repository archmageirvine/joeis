package irvine.oeis.a327;

import irvine.oeis.Combiner;

/**
 * A327085 Array read by descending antidiagonals: A(n,k) is the number of chiral pairs of colorings of the edges of a regular n-dimensional simplex using up to k colors.
 * @author Gregory Morse
 */
public class A327085 extends Combiner {

  /** Construct the sequence. */
  public A327085() {
    super(1, new A327083(), new A327083(false), SUBTRACT);
  }
}
