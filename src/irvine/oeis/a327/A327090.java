package irvine.oeis.a327;

import irvine.oeis.Combiner;

/**
 * A327090 Triangle read by rows: T(n,k) is the number of achiral colorings of the edges of a regular n-dimensional simplex using exactly k colors. Row n has (n+1)*n/2 columns.
 * @author Gregory Morse
 */
public class A327090 extends Combiner {

  /** Construct the sequence. */
  public A327090() {
    super(1, new A327088(), new A327089(), SUBTRACT);
  }
}
