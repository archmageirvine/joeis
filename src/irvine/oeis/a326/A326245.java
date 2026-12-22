package irvine.oeis.a326;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a001.A001519;
import irvine.oeis.a054.A054391;

/**
 * A326245 Number of crossing, non-capturing set partitions of {1..n}.
 * @author Gregory Morse
 */
public class A326245 extends LambdaSequence {

  /** Construct the sequence. */
  public A326245() {
    this(DirectSequence.forceCreate(0, new A001519()), DirectSequence.forceCreate(0, new A054391()));
  }

  private A326245(final DirectSequence a001519, final DirectSequence a054391) {
    super(0, n -> a054391.a(Z.valueOf(n)).subtract(a001519.a(Z.valueOf(n))));
  }
}
