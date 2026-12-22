package irvine.oeis.a105;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a001.A001358;

/**
 * A105997 Semiprime function n -&gt; A001358(n) applied three times to n.
 * @author Gregory Morse
 */
public class A105997 extends LambdaSequence {

  /** Construct the sequence. */
  public A105997() {
    this(DirectSequence.forceCreate(1, new A001358()));
  }

  private A105997(final DirectSequence a001358) {
    super(1, n -> a001358.a(a001358.a(a001358.a(Z.valueOf(n)))));
  }
}
