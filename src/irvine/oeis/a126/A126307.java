package irvine.oeis.a126;

import irvine.oeis.DirectSequence;
import irvine.oeis.a014.A014486;
import irvine.oeis.a090.A090996;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A126307 a(n) is the length of the leftmost ascent (i.e., height of the first peak) in the n-th Dyck path encoded by A014486(n).
 * @author Gregory Morse
 */
public class A126307 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A126307() {
    super(0, DirectSequence.create(new A090996()), new A014486());
  }
}
