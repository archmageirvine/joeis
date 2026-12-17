package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009787 Expansion of tanh(log(1+x)/cosh(x)).
 * @author Sean A. Irvine
 */
public class A009787 extends EgfSequence {

  /** Construct the sequence. */
  public A009787() {
    super(0, "tanh((log(1+x)/cosh(x)))");
  }
}
