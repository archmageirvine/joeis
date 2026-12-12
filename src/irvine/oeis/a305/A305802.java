package irvine.oeis.a305;

import irvine.oeis.a001.A001222;
import irvine.oeis.a091.A091222;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A305802 Difference in number of prime factors (when counted with multiplicity) between GF(2)[X] (carryless binary) and ordinary factorization: a(n) = A091222(n) - A001222(n).
 * @author Gregory Morse
 */
public class A305802 extends PairTransformSequence {

  /** Construct the sequence. */
  public A305802() {
    super(1, new A001222(), new A091222(), (n, u, v) -> v.subtract(u));
  }
}
