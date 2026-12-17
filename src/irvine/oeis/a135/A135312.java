package irvine.oeis.a135;

import irvine.oeis.gf.EgfSequence;

/**
 * A135312 Number of transitive reflexive binary relations R on n labeled elements where |{y : xRy}| &lt;= 2 for all x.
 *
 * E.g.f.: exp (x*exp(x) + x^2/2)
 * @author Georg Fischer
 */
public class A135312 extends EgfSequence {

  /** Construct the sequence. */
  public A135312() {
    super(0, "exp(((x*exp(x))+((x^2)/2)))");
  }
}
