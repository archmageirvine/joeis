package irvine.oeis.a225;

import irvine.oeis.gf.EgfSequence;

/**
 * A225147 a(n) = Im((1-I)^(1-n)*A_{n, 3}(I)) where A_{n, k}(x) are the generalized Eulerian polynomials.
 *
 * E.g.f.: -exp(-2*x)*sech(3*x)
 * @author Georg Fischer
 */
public class A225147 extends EgfSequence {

  /** Construct the sequence. */
  public A225147() {
    super(0, "-(exp((-(2*x)))*sech((3*x)))");
  }
}
