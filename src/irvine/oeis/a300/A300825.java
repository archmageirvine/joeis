package irvine.oeis.a300;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A300825 Filter sequence combining A300823(n) and A300824(n).
 * @author Gregory Morse
 */
public class A300825 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A300825() {
    super(1, new A300823(), new A300824());
  }
}
