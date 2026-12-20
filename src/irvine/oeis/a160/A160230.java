package irvine.oeis.a160;

import irvine.oeis.a004.A004760;
import irvine.oeis.transform.TupleTransformSequence;

/**
 * A160230 a(n) = A004760(n+2)-A160217(n), n&gt;=1.
 * @author Gregory Morse
 */
public class A160230 extends TupleTransformSequence {

  /** Construct the sequence. */
  public A160230() {
    super(1, (n, v) -> v[0].subtract(v[1]), "", new A004760().skip(2), new A160217());
  }
}
