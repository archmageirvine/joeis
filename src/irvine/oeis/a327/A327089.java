package irvine.oeis.a327;

import irvine.oeis.Combiner;

/**
 * A327089 Triangle read by rows: T(n,k) is the number of chiral pairs of colorings of the edges of a regular n-dimensional simplex using exactly k colors. Row n has (n+1)*n/2 columns.
 * @author Gregory Morse
 */
public class A327089 extends Combiner {

  /** Construct the sequence. */
  public A327089() {
    super(1, new A327087(), new A327088(), SUBTRACT);
  }
}
