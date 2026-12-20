package irvine.oeis.a000;

import irvine.oeis.gf.IntegerGfSequence;

/**
 * A000365 Number of genus 0 rooted planar maps with 4 faces and n vertices.
 * @author Sean A. Irvine
 */
public class A000365 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A000365() {
    super(3, "x^2*(9-4*x-(9+4*x)*sqrt(1-4*x))/(2*(1-4*x)^4)");
  }
}
