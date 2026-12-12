package irvine.oeis.a002;

import irvine.math.group.ReducedTotientInverse;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A002396 Inverse of reduced totient function.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A002396 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A002396() {
    super(new A002174(), ReducedTotientInverse::smallest);
  }
}
