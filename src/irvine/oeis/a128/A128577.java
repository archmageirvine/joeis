package irvine.oeis.a128;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A128577 Self-convolution of A128318.
 * @author Gregory Morse
 */
public class A128577 extends GfSequence {

  /** Construct the sequence. */
  public A128577() {
    super(0, SQ.square(Series.create(new A128318())));
  }
}
