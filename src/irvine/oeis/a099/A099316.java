package irvine.oeis.a099;

import irvine.oeis.a007.A007416;
import irvine.oeis.a065.A065331;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A099316 Greatest 3-smooth number dividing the n-th minimal number.
 * @author Gregory Morse
 */
public class A099316 extends DirectTransformSequence {
  /** Construct the sequence. */
  public A099316() {
    super(1, new A065331(), new A007416());
  }
}
