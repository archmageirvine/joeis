package irvine.oeis.a340;

import irvine.oeis.a005.A005408;
import irvine.oeis.a339.A339890;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A340102 Number of factorizations of 2n + 1 into an odd number of odd factors &gt; 1.
 * @author Gregory Morse
 */
public class A340102 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A340102() {
    super(0, new A339890(), new A005408());
  }
}
