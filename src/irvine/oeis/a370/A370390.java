package irvine.oeis.a370;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A370390 Number of permutations of [n] whose longest block is of length 2. A block of a permutation is a maximal sequence of consecutive integers which appear in consecutive positions.
 * @author Sean A. Irvine
 */
public class A370390 extends GfSequence {

  /** Construct the sequence. */
  public A370390() {
    super(0, Series.createSum("k! * x^k * ( ((1-x^2)/(1-x^3))^k - ((1-x)/(1-x^2))^k )", 0));
  }
}

