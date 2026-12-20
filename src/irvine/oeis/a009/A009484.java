package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009484 From the expansion of sin(sin(x)*x).
 * @author Sean A. Irvine
 */
public class A009484 extends EgfSequence {

  /** Construct the sequence. */
  public A009484() {
    super(0, 2, "sin(sin(x)*x)");
  }
}
