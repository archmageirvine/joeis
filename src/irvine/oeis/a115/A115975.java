package irvine.oeis.a115;

import irvine.oeis.PrependSequence;
import irvine.oeis.PrimePowerMergeSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a000.A000045;

/**
 * A115975 Numbers of the form p^k, where p is a prime and k is a Fibonacci number.
 * @author Gregory Morse
 */
public class A115975 extends PrependSequence {

  /** Construct the sequence. */
  public A115975() {
    super(1, new PrimePowerMergeSequence(new A000040(), new A000045().skip(2)), 1);
  }
}
