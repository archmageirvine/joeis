package irvine.oeis.a230;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a000.A000040;

/**
 * A230775 Smallest prime number greater than or equal to the square root of n.
 * @author Gregory Morse
 */
public class A230775 extends LambdaSequence {

  /** Construct the sequence. */
  public A230775() {
    this(DirectSequence.create(new A000040()), DirectSequence.create(new A230774()));
  }

  private A230775(final DirectSequence a000040, final DirectSequence a230774) {
    super(1, n -> a000040.a(a230774.a(Z.valueOf(n))));
  }
}
