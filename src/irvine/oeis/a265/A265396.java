package irvine.oeis.a265;

import irvine.oeis.transform.PairTransformSequence;

/**
 * A265396 Numerator of A265395(n)/A265394(n), record values / record positions in A265388.
 * @author Gregory Morse
 */
public class A265396 extends PairTransformSequence {

  /** Construct the sequence. */
  public A265396() {
    super(1, new A265395(), new A265394(), (n, v, p) -> v.divide(v.gcd(p)));
  }
}
