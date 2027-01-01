package irvine.oeis.a319;

import irvine.oeis.transform.EulerTransform;

/**
 * A319638 Number of non-isomorphic weight-n antichains of distinct sets whose dual is also an antichain of distinct sets.
 * @author Gregory Morse
 */
public class A319638 extends EulerTransform {

  /** Construct the sequence. */
  public A319638() {
    super(0, new A319625().skip(1), 1);
  }
}
