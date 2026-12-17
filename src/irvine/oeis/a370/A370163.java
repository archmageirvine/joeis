package irvine.oeis.a370;

import irvine.oeis.gf.EgfSequence;

/**
 * A370163 a(0) = 2, a(n) = (-1)^n + (-2)^n + (1/2) * Sum_{j=1..n} (1-(-1)^j-(-2)^j) * binomial(n,j) * a(n-j) for n &gt; 0.
 * @author Georg Fischer
 */
public class A370163 extends EgfSequence {

  /** Construct the sequence. */
  public A370163() {
    super(0, "((2*x^0)*(1+exp(x)))/(((1+exp(x))+exp((2*x)))-exp((3*x)))");
  }
}
