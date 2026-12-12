package irvine.oeis.a324;

import irvine.oeis.a306.A306386;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A324447 Number of labeled cyclic chord diagrams with n chords such that the minimal chord length equals three.
 * @author Gregory Morse
 */
public class A324447 extends PairTransformSequence {

  /** Construct the sequence. */
  public A324447() {
    super(3, new A306386().skip(3), new A324430().skip(3), (n, u, v) -> u.subtract(v));
  }
}
