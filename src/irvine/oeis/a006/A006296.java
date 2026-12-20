package irvine.oeis.a006;

import irvine.oeis.gf.IntegerGfSequence;

/**
 * A006296 Number of genus 1 rooted maps with 3 faces with n vertices.
 * @author Sean A. Irvine
 */
public class A006296 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A006296() {
    super(4, "x^2*(20*x+244*x^2+32*x^3-(20*x+144*x^2)*sqrt(1-4*x))/(2*sqrt(1-4*x)^11)");
  }
}
