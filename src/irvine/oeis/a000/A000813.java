package irvine.oeis.a000;

import irvine.oeis.gf.EgfSequence;

/**
 * A000813 Expansion of (sin x + cos x)/cos 4x.
 * @author Sean A. Irvine
 */
public class A000813 extends EgfSequence {

  /** Construct the sequence. */
  public A000813() {
    super(0, "(sin(x)+cos(x))/cos(4*x)");
  }
}
