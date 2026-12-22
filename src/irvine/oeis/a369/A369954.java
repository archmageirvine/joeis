package irvine.oeis.a369;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.a007.A007310;
import irvine.oeis.a126.A126706;

/**
 * A369954 Numbers k that are neither squarefree nor prime powers and also coprime to 6.
 * @author Gregory Morse
 */
public class A369954 extends IntersectionSequence {

  /** Construct the sequence. */
  public A369954() {
    super(1, new A007310(), new A126706());
  }
}
