package irvine.oeis.a052;

import irvine.oeis.transform.WeighTransformSequence;

/**
 * A052890 A simple grammar.
 * @author Sean A. Irvine
 */
public class A052890 extends WeighTransformSequence {

  /** Construct the sequence. */
  public A052890() {
    super(0, new A052869());
  }
}
