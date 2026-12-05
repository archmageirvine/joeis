package irvine.oeis.a167;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A167510 The number of bidirectional ballot sequences of length n, i.e., the number of 0-1 sequences of length n such that every prefix and every suffix has more 1's than 0's.
 * @author Sean A. Irvine
 */
public class A167510 extends GfSequence {

  /** Construct the sequence. */
  public A167510() {
    super(1, Series.createSum("(2*x)^(k)*(sqrt(1-4*x^2))/((1+sqrt(1-4*x^2))^(k)-(1-sqrt(1-4*x^2))^k)", 1));
  }
}

