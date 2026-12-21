package irvine.oeis.a105;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a001.A001358;

/**
 * A105998 Semiprime function n -&gt; A001358(n) applied four times to n.
 * @author Gregory Morse
 */
public class A105998 extends LambdaSequence {

  /** Construct the sequence. */
  public A105998() {
    this(DirectSequence.forceCreate(1, new A001358()));
  }

  private A105998(final DirectSequence a001358) {
    super(1, n -> a001358.a(a001358.a(a001358.a(a001358.a(Z.valueOf(n))))));
  }
}
