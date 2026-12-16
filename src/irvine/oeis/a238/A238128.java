package irvine.oeis.a238;

import irvine.oeis.BallotExtrema;

/**
 * A238128 Triangle read by rows: T(n,k) gives the number of ballot sequences of length n having largest descent k, n&gt;=0, 0&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A238128 extends BallotExtrema {

  /** Construct the sequence. */
  public A238128() {
    super(0, false, -1);
  }
}
