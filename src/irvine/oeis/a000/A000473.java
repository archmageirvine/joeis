package irvine.oeis.a000;

import irvine.oeis.gf.IntegerGfSequence;

/**
 * A000473 Number of genus 0 rooted maps with 5 faces and n vertices.
 * @author Sean A. Irvine
 */
public class A000473 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A000473() {
    super(4, "x^3*(27-20*x-16*x^2-(27+20*x)*sqrt(1-4*x))/sqrt(1-4*x)^11");
  }
}
