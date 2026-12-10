package irvine.oeis.a402;

import irvine.oeis.a000.A000009;
import irvine.oeis.transform.HankelTransformSequence;

/**
 * A402924 Hankel transform of the numbers of partitions into distinct parts (A000009).
 * @author Sean A. Irvine
 */
public class A402924 extends HankelTransformSequence {

  /** Construct the sequence. */
  public A402924() {
    super(1, new A000009());
  }
}
