package irvine.oeis.a108;

import irvine.math.z.Z;
import irvine.oeis.gf.SeriesReversionSequence;
import irvine.oeis.transform.InvertTransform;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A108996 G.f.: A(x) = x/series_reversion(x*G108993(x)) where G108993(x) is g.f. of A108993.
 * @author Gregory Morse
 */
public class A108996 extends InvertTransform {

  /** Construct the sequence. */
  public A108996() {
    super(0, new SimpleTransformSequence(new SeriesReversionSequence(0, new A108993()), Z::negate));
  }
}
