package irvine.oeis.a351;

import irvine.oeis.a291.A291759;

/**
 * A351032 a(n) = Product_{d|n, d&lt;n} A019565(A291759(d)).
 * @author Gregory Morse
 */
public class A351032 extends A351031 {

  /** Construct the sequence. */
  public A351032() {
    super(new A291759());
  }
}
