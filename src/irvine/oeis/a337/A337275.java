package irvine.oeis.a337;

import irvine.math.z.Z;
import irvine.oeis.a000.A000040;
import irvine.oeis.transform.DirectTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A337275 Index of appearance of 2*prime(n) in A336957, or -1 if 2*prime(n) never appears.
 * @author Gregory Morse
 */
public class A337275 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A337275() {
    super(1, new A337066(), new SimpleTransformSequence(new A000040(), Z::multiply2));
  }
}
