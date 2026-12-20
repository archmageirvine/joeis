package irvine.oeis.a007;

import irvine.oeis.gf.IntegerGfSequence;

/**
 * A007853 Number of maximal antichains in rooted plane trees on n nodes.
 * @author Sean A. Irvine
 */
public class A007853 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A007853() {
    super(1, "(3-2*x-sqrt(1-4*x)-2*sqrt(((1+2*x)*sqrt(1-4*x)+1-8*x+2*x^2)/2))/4");
  }
}
