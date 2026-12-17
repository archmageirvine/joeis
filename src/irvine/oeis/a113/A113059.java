package irvine.oeis.a113;

import irvine.oeis.gf.EgfSequence;

/**
 * A113059 a(n) = n! * Sum_{k=0..n} A000296(k)/k!.
 *
 * E.g.f.: exp(exp(x)-1-x)/(1-x)
 * @author Georg Fischer
 */
public class A113059 extends EgfSequence {

  /** Construct the sequence. */
  public A113059() {
    super(0, "exp(((exp(x)-1)-x))/(1-x)");
  }
}
