package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009330 Expansion of log(1+sin(tanh(x))).
 * @author Sean A. Irvine
 */
public class A009330 extends EgfSequence {

  /** Construct the sequence. */
  public A009330() {
    super(0, "log(1+sin(tanh(x)))");
  }
}
