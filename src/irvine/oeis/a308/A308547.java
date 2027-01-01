package irvine.oeis.a308;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.SumRepresentationSequence;
import irvine.oeis.a003.A003586;

/**
 * A308547 Number of ways to write n as a^2 + 2*b^2 + 2^c*3^d, where a,b,c,d are nonnegative integers.
 * @author Gregory Morse
 */
public class A308547 extends SumRepresentationSequence {

  private A308547(final DirectSequence smooth) {
    super(1, Z::square, k -> k.square().multiply2(), smooth::a);
  }

  /** Construct the sequence. */
  public A308547() {
    this(DirectSequence.create(0, new A003586()));
  }
}
