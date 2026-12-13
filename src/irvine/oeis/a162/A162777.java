package irvine.oeis.a162;

import irvine.oeis.a153.A153003;
import irvine.oeis.a153.A153006;
import irvine.oeis.transform.TupleTransformSequence;

/**
 * A162777 a(n) = A153003(n) - A153006(n).
 * @author Gregory Morse
 */
public class A162777 extends TupleTransformSequence {

  /** Construct the sequence. */
  public A162777() {
    super(0, (n, v) -> v[0].subtract(v[1]), "", new A153003(), new A153006());
  }
}
