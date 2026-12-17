package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009308 Expansion of log(1+log(1+sin(x))).
 * @author Sean A. Irvine
 */
public class A009308 extends EgfSequence {

  /** Construct the sequence. */
  public A009308() {
    super(0, "log(1+log(1+sin(x)))");
  }
}
