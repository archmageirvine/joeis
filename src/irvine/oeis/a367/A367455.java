package irvine.oeis.a367;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.a047.A047253;
import irvine.oeis.a126.A126706;

/**
 * A367455 Numbers not divisible by 6 that are neither squarefree nor prime powers.
 * @author Gregory Morse
 */
public class A367455 extends IntersectionSequence {

  /** Construct the sequence. */
  public A367455() {
    super(1, new A047253(), new A126706());
  }
}
