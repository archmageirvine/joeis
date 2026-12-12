package irvine.oeis.a173;

import irvine.oeis.a048.A048883;
import irvine.oeis.a160.A160121;
import irvine.oeis.transform.TupleTransformSequence;

/**
 * A173451 a(n) = A048883(n-1) - A160121(n).
 * @author Gregory Morse
 */
public class A173451 extends TupleTransformSequence {

  /** Construct the sequence. */
  public A173451() {
    super(1, (n, v) -> v[0].subtract(v[1]), "", new A048883(), new A160121());
  }
}
