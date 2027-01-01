package irvine.oeis.a370;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A370761 Expansion of Product_{k&gt;=1} (1 + 2^(k+1)*x^k) * (1 + 2^(k-1)*x^k).
 * @author Gregory Morse
 */
public class A370761 extends GfSequence {

  /** Construct the sequence. */
  public A370761() {
    super(0, Series.createProduct("(1+2^(k+1)*x^k)*(1+2^(k-1)*x^k)", 1));
  }
}
