package irvine.oeis.a000;

import irvine.oeis.gf.IntegerGfSequence;

/**
 * A000502 Number of genus 0 rooted maps with 6 faces and n vertices.
 * @author Sean A. Irvine
 */
public class A000502 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A000502() {
    super(5, "x^4*(189-168*x-304*x^2-(189+168*x)*sqrt(1-4*x))/(1-4*x)^7");
  }
}
