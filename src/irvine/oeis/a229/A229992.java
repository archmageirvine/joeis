package irvine.oeis.a229;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a061.A061214;

/**
 * A229992 Numbers for which A061214(n) + 1 is prime, where A061214(n) = product of composite numbers between prime(n) and prime(n+1) .
 * @author Gregory Morse
 */
public class A229992 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A229992() {
    super(2, 2, new A061214().skip(1), t -> t.add(1).isProbablePrime());
  }
}
