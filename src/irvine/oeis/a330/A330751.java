package irvine.oeis.a330;

import irvine.oeis.a319.A319626;
import irvine.oeis.transform.OrdinalTransformSequence;

/**
 * A330751 Number of values of k, 1 &lt;= k &lt;= n, with A319626(k) = A319626(n), where A319626(n) gives the numerator of rational valued primorial deflation of n.
 * @author Gregory Morse
 */
public class A330751 extends OrdinalTransformSequence {

  /** Construct the sequence. */
  public A330751() {
    super(1, new A319626());
  }
}
