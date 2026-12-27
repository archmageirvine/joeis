package irvine.oeis.a353;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a350.A350174;

/**
 * A353024 Largest k such that A007504(k) &lt;= n^2.
 * @author Gregory Morse
 */
public class A353024 extends LambdaSequence {

  /** Construct the sequence. */
  public A353024() {
    this(DirectSequence.forceCreate(0, new A350174()));
  }

  private A353024(final DirectSequence a350174) {
    super(1, n -> a350174.a(Z.valueOf(n).square()));
  }
}
