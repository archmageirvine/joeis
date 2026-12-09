package irvine.oeis.a286;

import irvine.oeis.a046.A046523;
import irvine.oeis.a112.A112049;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A286466 Compound filter: a(n) = P(A112049(n), A046523(n)), where P(n,k) is sequence A000027 used as a pairing function.
 * function.
 * @author Gregory Morse
 */
public class A286466 extends PairTransformSequence {

  /** Construct the sequence. */
  public A286466() {
    super(1, new A112049(), new A046523());
  }
}
