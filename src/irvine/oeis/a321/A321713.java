package irvine.oeis.a321;

import irvine.math.group.ReducedTotientInverse;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A321713
 * @author Gregory Morse
 */
public class A321713 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A321713() {
    super(new A000027(), ReducedTotientInverse::count);
  }
}
