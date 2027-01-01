package irvine.oeis.a379;

import irvine.oeis.a376.A376936;
import irvine.oeis.transform.ComplementaryDivisorPairs;

/**
 * A379552 Number of pairs (d, k/d), d &lt; k/d, such that d|k, rad(d) = rad(k/d) = rad(k), but d|k/d, for k = A376936(n), where rad = A007947.
 * @author Gregory Morse
 */
public class A379552 extends ComplementaryDivisorPairs {

  /** Construct the sequence. */
  public A379552() {
    super(new A376936(), Kind.TWO_CUBES);
  }
}
