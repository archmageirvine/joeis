package irvine.oeis.a396;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A396841 a(n) = Sum_{k=0..n} H(n)/(H(k)*H(n-k)) for n &gt;= 0, where H(n) = Product_{k=0..n} k^k is the hyperfactorial of n (A002109).
 * @author Gregory Morse
 */
public class A396841 extends RowSumSequence {

  /** Construct the sequence. */
  public A396841() {
    super(0, new A396840());
  }
}
