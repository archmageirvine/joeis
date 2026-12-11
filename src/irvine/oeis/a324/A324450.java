package irvine.oeis.a324;

import irvine.oeis.transform.PairTransformSequence;

/**
 * A324450 Number of labeled cyclic chord diagrams with n chords such that the minimal chord length equals six.
 * @author Gregory Morse
 */
public class A324450 extends PairTransformSequence {

  /** Construct the sequence. */
  public A324450() {
    super(6, new A324432().skip(6), new A324433().skip(6), (n, u, v) -> u.subtract(v));
  }
}
