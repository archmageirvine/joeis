package irvine.oeis.a141;

import irvine.math.group.ReducedTotientInverse;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A141162 Smallest k such that lambda(k) = n, or 0 if there is no such k.
 * @author Gregory Morse
 */
public class A141162 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A141162() {
    super(new A000027(), ReducedTotientInverse::smallest);
  }
}
