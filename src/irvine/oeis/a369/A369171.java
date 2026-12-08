package irvine.oeis.a369;

import irvine.math.z.Z;
import irvine.oeis.Combiner;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a000.A000688;
import irvine.oeis.a046.A046660;

/**
 * A369171 Numbers k such that A000688(k) = A046660(k+1).
 * @author Gregory Morse
 */
public class A369171 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A369171() {
    super(1, 1, new Combiner(new A000688(), new A046660().skip(1), Combiner.SUBTRACT), Z::isZero);
  }
}
