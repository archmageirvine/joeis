package irvine.oeis.a374;

import irvine.oeis.a196.A196563;
import irvine.oeis.a196.A196564;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A374097 a(n) = A196563(n)*A196564(n).
 * @author Gregory Morse
 */
public class A374097 extends PairTransformSequence {

  /** Construct the sequence. */
  public A374097() {
    super(0, new A196563(), new A196564(), (n, u, v) -> u.multiply(v));
  }
}
