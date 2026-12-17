package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009134 Expansion of cosh(log(1+x)*cosh(x)).
 * @author Sean A. Irvine
 */
public class A009134 extends EgfSequence {

  /** Construct the sequence. */
  public A009134() {
    super(0, "cosh((log(1+x)*cosh(x)))");
  }
}
