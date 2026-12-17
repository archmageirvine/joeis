package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009380 Expansion of log(1+tan(x)/cos(x)).
 * @author Sean A. Irvine
 */
public class A009380 extends EgfSequence {

  /** Construct the sequence. */
  public A009380() {
    super(0, "log(1+(tan(x)/cos(x)))");
  }
}
