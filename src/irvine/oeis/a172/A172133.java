package irvine.oeis.a172;

import irvine.oeis.a087.A087565;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A172133 Smallest k such that n(n+1)(n+2)...(n+k-1)+1 is prime.
 * @author Gregory Morse
 */
public class A172133 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A172133() {
    super(1, new A087565(), u -> u.add(1));
  }
}
