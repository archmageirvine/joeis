package irvine.oeis.a171;

import irvine.math.function.Functions;
import irvine.oeis.a003.A003627;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A171747 Smallest prime &gt; n-th prime of the form 3*k-1.
 * @author Gregory Morse
 */
public class A171747 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A171747() {
    super(1, new A003627(), v -> Functions.NEXT_PRIME.z(v));
  }
}
