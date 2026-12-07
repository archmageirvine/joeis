package irvine.oeis.a099;

import irvine.oeis.a001.A001477;
import irvine.oeis.transform.FactorialBaseLeadingDigitSequence;

/**
 * A099563 a(0) = 0; for n &gt; 0, a(n) = final nonzero number in the sequence n, f(n,2), f(f(n,2),3), f(f(f(n,2),3),4),..., where f(n,d) = floor(n/d); the most significant digit in the factorial base representation of n.
 * f(f(f(n,2),3),4),..., where f(n,d) = floor(n/d); the most significant digit in the factorial base representation
 * of n.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A099563 extends FactorialBaseLeadingDigitSequence {

  /** Construct the sequence. */
  public A099563() {
    super(0, new A001477());
  }
}
