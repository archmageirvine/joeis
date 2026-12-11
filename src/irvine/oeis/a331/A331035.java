package irvine.oeis.a331;

import irvine.oeis.DirectSequence;
import irvine.oeis.a019.A019276;
import irvine.oeis.a019.A019295;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A331035 a(n) = sigma^m(N)/N for N = A019276(n) (megaperfect numbers), where m(N) = min {m: N | sigma^m(N)} reaches record values; sigma^m is m-fold iteration of A000203.
 * @author Gregory Morse
 */
public class A331035 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A331035() {
    super(1, DirectSequence.create(new A019295()), new A019276());
  }
}
