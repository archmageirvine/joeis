package irvine.oeis.a213;

import irvine.oeis.a001.A001177;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A213648 The minimum number of 1's in the relation n*[n,1,1,...,1,n] = [x,...,x] between simple continued fractions.
 * @author Gregory Morse
 */
public class A213648 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A213648() {
    super(2, new A001177().skip(), v -> v.subtract(1));
  }
}
