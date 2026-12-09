package irvine.oeis.a286;

import irvine.math.z.Z;
import irvine.oeis.PrependSequence;
import irvine.oeis.a112.A112049;
import irvine.oeis.a278.A278223;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A286465 Compound filter: a(1) = 1, a(n) = P(A112049(n-1), A278223(n)), where P(n,k) is sequence A000027 used as a pairing function.
 * pairing function.
 * @author Gregory Morse
 */
public class A286465 extends PrependSequence {

  /** Construct the sequence. */
  public A286465() {
    super(1, new PairTransformSequence(1, new A112049(), new A278223().skip(1)), Z.ONE);
  }
}
