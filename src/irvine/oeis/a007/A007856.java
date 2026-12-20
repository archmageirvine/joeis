package irvine.oeis.a007;

import irvine.oeis.gf.IntegerGfSequence;

/**
 * A007856 Subtrees in rooted plane trees on n nodes.
 * @author Sean A. Irvine
 */
public class A007856 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A007856() {
    super(1, "(1+1/sqrt(1-4*x))*(1+sqrt(1-4*x)-2*sqrt((1-10*x+sqrt(1-4*x))/2))/8");
  }
}
