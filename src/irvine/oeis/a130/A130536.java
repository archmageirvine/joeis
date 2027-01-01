package irvine.oeis.a130;

import irvine.math.z.Z;
import irvine.oeis.a057.A057856;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A130536 Prime numbers arising from A057856.
 * @author Gregory Morse
 */
public class A130536 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A130536() {
    super(1, new A057856(), (n, k) -> Z.valueOf(n).pow(k).add(Z.valueOf(n + 1L).pow(k)));
  }
}
