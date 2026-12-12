package irvine.oeis.a168;

import irvine.oeis.a005.A005117;
import irvine.oeis.a167.A167707;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A168241 n-th squarefree number plus n-th non-single or nonisolated number.
 * @author Gregory Morse
 */
public class A168241 extends PairTransformSequence {

  /** Construct the sequence. */
  public A168241() {
    super(1, new A005117(), new A167707(), (n, u, v) -> u.add(v));
  }
}
