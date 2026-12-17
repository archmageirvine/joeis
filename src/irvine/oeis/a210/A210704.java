package irvine.oeis.a210;

import irvine.oeis.a002.A002581;
import irvine.oeis.prime.PrimePrefixSequence;

/**
 * A210704 Primes formed by initial digits of 3^(1/3) = A002581, i.e., of the form floor[3^(1/3)*10^k].
 * @author Georg Fischer
 */
public class A210704 extends PrimePrefixSequence {

  /** Construct the sequence. */
  public A210704() {
    super(new A002581(), 2);
  }
}
