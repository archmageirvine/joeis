package irvine.oeis.a006;

import irvine.oeis.gf.IntegerGfSequence;

/**
 * A006295 Number of genus 1 rooted maps with 2 faces with n vertices.
 * @author Sean A. Irvine
 */
public class A006295 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A006295() {
    super(3, "x*(2*x+48*x^2-(2*x+12*x^2)*sqrt(1-4*x))/(4*(1-4*x)^4)");
  }
}
