package irvine.oeis.a054;

import irvine.oeis.a003.A003030;
import irvine.oeis.transform.EgfExponentialTransform;

/**
 * A054948 Number of labeled semi-strong digraphs on n nodes.
 * @author Sean A. Irvine
 */
public class A054948 extends EgfExponentialTransform {

  /** Construct the sequence. */
  public A054948() {
    super(new A003030());
  }
}
