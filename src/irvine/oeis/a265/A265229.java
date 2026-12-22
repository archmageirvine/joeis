package irvine.oeis.a265;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a278.A278990;

/**
 * A265229 Number of n X 2 arrays containing 2 copies of 0..n-1 with no equal vertical neighbors and new values introduced sequentially from 0.
 * @author Gregory Morse
 */
public class A265229 extends LambdaSequence {

  /** Construct the sequence. */
  public A265229() {
    this(DirectSequence.forceCreate(0, new A278990()));
  }

  private A265229(final DirectSequence a278990) {
    super(0, n -> Integers.SINGLETON.sum(0, n, k -> a278990.a(Z.valueOf(k))));
  }
}
