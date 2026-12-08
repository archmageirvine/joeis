package irvine.oeis.a337;

import irvine.math.z.Z;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.DirectTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A337276 Index of appearance of 2*n in A336957, or -1 if 2*n never appears.
 * @author Gregory Morse
 */
public class A337276 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A337276() {
    super(1, new A337066(), new SimpleTransformSequence(new A000027(), Z::multiply2));
  }
}
