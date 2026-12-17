package irvine.oeis.a302;

import irvine.oeis.a002.A002408;
import irvine.oeis.transform.EgfExponentialTransform;

/**
 * A302201 E.g.f.: exp (e.g.f. for the "cusp form" A002408).
 * @author Georg Fischer
 */
public class A302201 extends EgfExponentialTransform {

  /** Construct the sequence. */
  public A302201() {
    super(new A002408().skip());
  }
}
