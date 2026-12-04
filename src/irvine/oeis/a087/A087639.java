package irvine.oeis.a087;

import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A087639 E.g.f.: Product_{m &gt;= 1} (1+x^(2*m)/(2*m)) (even powers only).
 * @author Sean A. Irvine
 */
public class A087639 extends EgfSequence {

  /** Construct the sequence. */
  public A087639() {
    super(0, 2, Series.createProduct("1+(1/(2*k))*x^(2*k)", 1, k -> k / 2));
  }
}
