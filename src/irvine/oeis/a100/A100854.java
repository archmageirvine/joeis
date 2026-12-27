package irvine.oeis.a100;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a002.A002376;

/**
 * A100854 Least number of positive cubes that sum to n^2.
 * @author Gregory Morse
 */
public class A100854 extends LambdaSequence {

  /** Construct the sequence. */
  public A100854() {
    this(DirectSequence.forceCreate(1, new A002376()));
  }

  private A100854(final DirectSequence a002376) {
    super(1, n -> a002376.a(Z.valueOf(n).square()));
  }
}
