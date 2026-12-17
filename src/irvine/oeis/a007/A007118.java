package irvine.oeis.a007;

import irvine.oeis.gf.EgfSequence;

/**
 * A007118 Expansion of e.g.f. (1+x)^sin(x).
 * @author Sean A. Irvine
 */
public class A007118 extends EgfSequence {

  /** Construct the sequence. */
  public A007118() {
    super(0, "exp((sin(x)*log(1+x)))");
  }
}
