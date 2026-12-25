package irvine.oeis.a213;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A213623 Numbers n such that the denominator of the Bernoulli polynomial B(n,x) equals the Clausen number C(n), {n | A144845(n) = A141056(n)}.
 * @author Gregory Morse
 */
public class A213623 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A213623() {
    super(0, 0, new A213621(), Z.ONE);
  }
}
