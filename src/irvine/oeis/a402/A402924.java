package irvine.oeis.a402;

import irvine.oeis.a000.A000009;
import irvine.oeis.transform.HankelTransformSequence;

/**
 * A402924 allocated for Sambuddha Sarkar.
 * @author Sean A. Irvine
 */
public class A402924 extends HankelTransformSequence {

  /** Construct the sequence. */
  public A402924() {
    super(1, new A000009());
  }
}
