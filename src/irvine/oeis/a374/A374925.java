package irvine.oeis.a374;

import irvine.oeis.a088.A088305;
import irvine.oeis.a242.A242551;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A374925 Number of n-color compositions of n having at least one pair of adjacent parts that are the same color.
 * @author Gregory Morse
 */
public class A374925 extends PairTransformSequence {

  /** Construct the sequence. */
  public A374925() {
    super(0, new A088305(), new A242551(), (n, u, v) -> u.subtract(v));
  }
}
