package irvine.oeis.a238;

import irvine.oeis.BallotExtrema;

/**
 * A238129 Triangle read by rows: T(n,k) gives the number of ballot sequences of length n having largest ascent k, n&gt;=0, 0&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A238129 extends BallotExtrema {

  /** Construct the sequence. */
  public A238129() {
    super(0, true, -1);
  }
}
