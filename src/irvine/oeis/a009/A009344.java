package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009344 Expansion of log(1 + sin(x)^2).
 * @author Sean A. Irvine
 */
public class A009344 extends EgfSequence {

  /** Construct the sequence. */
  public A009344() {
    super(0, 2, "log(1 + sin(x)^2)");
  }
}
