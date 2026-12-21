package irvine.oeis.a229;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a061.A061214;

/**
 * A229991 Numbers for which A061214(n) - 1 is prime, where A061214(n) = product of composite numbers between prime(n) and prime(n+1) .
 * @author Gregory Morse
 */
public class A229991 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A229991() {
    super(2, 2, new A061214().skip(1), t -> t.subtract(1).isProbablePrime());
  }
}
