package irvine.oeis.a001;

import irvine.math.series.Series;
import irvine.oeis.Sequence;
import irvine.oeis.a008.A008408;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A001942 Expansion of reciprocal of theta series of Leech lattice.
 * @author Sean A. Irvine
 */
public class A001942 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A001942() {
    // Use the theta series from next(), not the inherited Eisenstein coefficients.
    super(0, SQ.divide(SQ.one(), Series.create((Sequence) new A008408())));
  }
}
