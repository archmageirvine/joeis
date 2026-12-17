package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009652 Expansion of tan(log(1+x)/cos(x)).
 * @author Sean A. Irvine
 */
public class A009652 extends EgfSequence {

  /** Construct the sequence. */
  public A009652() {
    super(0, "tan((log(1+x)/cos(x)))");
  }
}
