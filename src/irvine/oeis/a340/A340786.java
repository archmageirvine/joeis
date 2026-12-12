package irvine.oeis.a340;

import irvine.math.z.Z;
import irvine.oeis.RestrictedFactorizationSequence;
import irvine.oeis.a008.A008586;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A340786 Number of factorizations of 4n into an even number of even factors &gt; 1.
 * @author Gregory Morse
 */
public class A340786 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A340786() {
    super(1, new RestrictedFactorizationSequence(Z::isEven, false, k -> (k & 1) == 0), new A008586());
  }
}
