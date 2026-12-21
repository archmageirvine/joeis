package irvine.oeis.a109;

import irvine.oeis.InterleaveSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a054.A054265;

/**
 * A109921 a(2n) = prime(n). a(2n+1) = sum of composite numbers between prime(n) and prime(n+1). We define a(1) = 1.
 * @author Gregory Morse
 */
public class A109921 extends PrependSequence {

  /** Construct the sequence. */
  public A109921() {
    super(1, new InterleaveSequence(1, new A000040(), new A054265()), 1);
  }
}
