package irvine.oeis.a120;

import irvine.oeis.gf.EgfSequence;

/**
 * A120368 a(n) = number of sequences (a_1, a_2, ..., a_n) in {1,2,...,n} such that the range {a_1, a_2, ..., a_n} is an interval.
 *
 * E.g.f.: (3-2*exp(x)+x*exp(x))/(exp(x)-2)^2
 * @author Georg Fischer
 */
public class A120368 extends EgfSequence {

  /** Construct the sequence. */
  public A120368() {
    super(0, "((3-(2*exp(x)))+(x*exp(x)))/((exp(x)-2)^2)");
  }
}
