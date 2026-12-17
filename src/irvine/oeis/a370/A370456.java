package irvine.oeis.a370;

import irvine.oeis.gf.EgfSequence;

/**
 * A370456 a(0) = 1, a(n) = (1/2) * Sum_{j=1..n} (1-(-1)^j-(-2)^j) * binomial(n,j) * a(n-j) for n &gt; 0.
 * @author Georg Fischer
 */
public class A370456 extends EgfSequence {

  /** Construct the sequence. */
  public A370456() {
    super(0, "((2*x^0)*exp((2*x)))/(((1+exp(x))+exp((2*x)))-exp((3*x)))");
  }
}
