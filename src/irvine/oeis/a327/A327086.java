package irvine.oeis.a327;

import irvine.oeis.Combiner;

/**
 * A327086 Array read by descending antidiagonals: A(n,k) is the number of achiral colorings of the edges of a regular n-dimensional simplex using up to k colors.
 * @author Gregory Morse
 */
public class A327086 extends Combiner {

  /** Construct the sequence. */
  public A327086() {
    super(1, new A327083(false), new A327085(), SUBTRACT);
  }
}
