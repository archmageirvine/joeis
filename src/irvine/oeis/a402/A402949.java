package irvine.oeis.a402;

import irvine.oeis.a015.A015128;
import irvine.oeis.transform.HankelTransformSequence;

/**
 * A402949 allocated for Sambuddha Sarkar.
 * @author Sean A. Irvine
 */
public class A402949 extends HankelTransformSequence {

  /** Construct the sequence. */
  public A402949() {
    super(1, new A015128());
  }
}
