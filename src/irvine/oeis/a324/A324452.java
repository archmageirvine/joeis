package irvine.oeis.a324;

import irvine.oeis.transform.PairTransformSequence;

/**
 * A324452 Number of labeled cyclic chord diagrams with n chords such that the minimal chord length equals eight.
 * @author Gregory Morse
 */
public class A324452 extends PairTransformSequence {

  /** Construct the sequence. */
  public A324452() {
    super(8, new A324434().skip(8), new A324435().skip(8), (n, u, v) -> u.subtract(v));
  }
}
