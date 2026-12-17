package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009148 Expansion of cosh(sin(x)*log(1+x)).
 * @author Sean A. Irvine
 */
public class A009148 extends EgfSequence {

  /** Construct the sequence. */
  public A009148() {
    super(0, "cosh((sin(x)*log(1+x)))");
  }
}
