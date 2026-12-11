package irvine.oeis.a324;

import irvine.oeis.transform.PairTransformSequence;

/**
 * A324449 Number of labeled cyclic chord diagrams with n chords such that the minimal chord length equals five.
 * @author Gregory Morse
 */
public class A324449 extends PairTransformSequence {

  /** Construct the sequence. */
  public A324449() {
    super(5, new A324431().skip(5), new A324432().skip(5), (n, u, v) -> u.subtract(v));
  }
}
