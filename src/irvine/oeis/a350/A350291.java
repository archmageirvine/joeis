package irvine.oeis.a350;

import irvine.math.z.Binomial;
import irvine.oeis.a000.A000012;
import irvine.oeis.gf.FactorialSquareTransform;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A350291 a(n) = 4^n*lim_{x-&gt;0} F(2*n) where F(n) = (d/dx)F(n-1) for n &gt;= 1 and F(0) = exp(BesselI(0, x) - 1).
 * @author Gregory Morse
 */
public class A350291 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A350291() {
    super(new FactorialSquareTransform(new A000012(), true), (n, term) -> term.multiply(Binomial.binomial(2L * n, n)));
  }
}
