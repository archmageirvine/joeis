package irvine.oeis.a346;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.PrependSequence;
import irvine.oeis.a008.A008578;
import irvine.oeis.gf.EgfSequence;

/**
 * A346430 E.g.f.: 1 / (1 - x - Sum_{k&gt;=2} prime(k-1) * x^k / k!).
 * @author Gregory Morse
 */
public class A346430 extends EgfSequence {

  /** Construct the sequence. */
  public A346430() {
    super(0, SQ.inverse(SQ.subtract(SQ.one(), Series.createEgf(new PrependSequence(0, new A008578(), Z.ZERO)))));
  }
}
