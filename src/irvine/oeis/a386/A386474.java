package irvine.oeis.a386;

import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A386474 Number of sets of lists of [n] such that no list is longer than the total number of lists.
 * @author Sean A. Irvine
 */
public class A386474 extends EgfSequence {

  /** Construct the sequence. */
  public A386474() {
    super(0, Series.createSum("((x - x^(k+1))/(1 - x))^k / k!", 0));
  }
}
