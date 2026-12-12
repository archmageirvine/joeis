package irvine.oeis.a324;

import irvine.oeis.transform.PairTransformSequence;

/**
 * A324451 Number of labeled cyclic chord diagrams with n chords such that the minimal chord length equals seven.
 * @author Gregory Morse
 */
public class A324451 extends PairTransformSequence {

  /** Construct the sequence. */
  public A324451() {
    super(7, new A324433().skip(7), new A324434().skip(7), (n, u, v) -> u.subtract(v));
  }
}
