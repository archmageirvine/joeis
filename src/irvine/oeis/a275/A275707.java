package irvine.oeis.a275;

import irvine.oeis.gf.EgfSequence;

/**
 * A275707 Number of partial functions f:{1,2,...,n}-&gt;{1,2,...,n} such that every element in the domain of definition of f is mapped to a fixed point or to an element that is undefined by f.
 *
 * E.g.f.: exp(2*x*exp(x))
 * @author Georg Fischer
 */
public class A275707 extends EgfSequence {

  /** Construct the sequence. */
  public A275707() {
    super(0, "exp(((2*x)*exp(x)))");
  }
}
