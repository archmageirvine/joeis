package irvine.oeis.a163;

import irvine.oeis.transform.TupleTransformSequence;

/**
 * A163897 a(n) = A163531(n)-A163547(n).
 * @author Gregory Morse
 */
public class A163897 extends TupleTransformSequence {

  /** Construct the sequence. */
  public A163897() {
    super(0, (n, v) -> v[0].subtract(v[1]), "", new A163531(), new A163547());
  }
}
