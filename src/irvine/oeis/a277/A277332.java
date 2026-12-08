package irvine.oeis.a277;

import irvine.oeis.a003.A003714;
import irvine.oeis.a253.A253565;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A277332 a(n) = A253565(A003714(n)).
 * @author Gregory Morse
 */
public class A277332 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A277332() {
    this(MemorySequence.cachedSequence(new A253565()));
  }

  private A277332(final MemorySequence value) {
    super(0, new A003714(), v -> value.a(v));
  }
}
