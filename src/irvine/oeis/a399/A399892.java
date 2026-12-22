package irvine.oeis.a399;

import irvine.oeis.gf.GfSequence;

/**
 * A399892 Number of spanning trees of the 3 X n Klein bottle grid graph using exactly 3 twist edges.
 * @author Gregory Morse
 */
public class A399892 extends GfSequence {

  /** Construct the sequence. */
  public A399892() {
    super(1, "20*x^2*(1-24*x^2+2*x^3)/((1-x)^2*(1-23*x+x^2)^2)");
  }
}
