package irvine.oeis.a366;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A366791
 * @author Gregory Morse
 */
public class A366791 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A366791() {
    super(1, new A366388(), new A366788().skip());
  }
}
