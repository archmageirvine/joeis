package irvine.oeis.a229;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a001.A001481;
import irvine.oeis.a064.A064875;

/**
 * A229140 Smallest k such that k^2 + l^2 = n-th number expressible as sum of two squares (A001481).
 * @author Gregory Morse
 */
public class A229140 extends LambdaSequence {

  /** Construct the sequence. */
  public A229140() {
    this(DirectSequence.forceCreate(1, new A001481()), DirectSequence.forceCreate(0, new A064875()));
  }

  private A229140(final DirectSequence a001481, final DirectSequence a064875) {
    super(1, n -> a064875.a(a001481.a(Z.valueOf(n))));
  }
}
