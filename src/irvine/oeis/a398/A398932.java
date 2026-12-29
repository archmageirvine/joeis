package irvine.oeis.a398;

import irvine.oeis.gf.GfSequence;

/**
 * A398932 allocated for Ali Jafari.
 * @author Sean A. Irvine
 */
public class A398932 extends GfSequence {

  /** Construct the sequence. */
  public A398932() {
    super(0, "(3+sqrt(1-4*x))*A108081(x)/2");
  }
}

