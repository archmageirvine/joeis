package irvine.oeis.a346;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.PrependSequence;
import irvine.oeis.a008.A008578;
import irvine.oeis.gf.EgfSequence;

/**
 * A346791 E.g.f.: 1 / (1 + x + Sum_{k&gt;=2} prime(k-1) * x^k / k!).
 * @author Gregory Morse
 */
public class A346791 extends EgfSequence {

  /** Construct the sequence. */
  public A346791() {
    super(0, SQ.inverse(SQ.add(SQ.one(), Series.createEgf(new PrependSequence(0, new A008578(), Z.ZERO)))));
  }
}
