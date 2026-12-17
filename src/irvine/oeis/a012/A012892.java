package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012892 E.g.f.: sinh(sin(x)+log(x+1)).
 * @author Sean A. Irvine
 */
public class A012892 extends EgfSequence {

  /** Construct the sequence. */
  public A012892() {
    super(0, "sinh((sin(x)+log(1+x)))");
  }
}
