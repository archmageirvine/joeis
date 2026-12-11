package irvine.oeis.a324;

import irvine.oeis.transform.PairTransformSequence;

/**
 * A324448 Number of labeled cyclic chord diagrams with n chords such that the minimal chord length equals four.
 * @author Gregory Morse
 */
public class A324448 extends PairTransformSequence {

  /** Construct the sequence. */
  public A324448() {
    super(4, new A324430().skip(4), new A324431().skip(4), (n, u, v) -> u.subtract(v));
  }
}
